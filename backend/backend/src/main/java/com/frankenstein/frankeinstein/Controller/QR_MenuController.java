package com.frankenstein.frankeinstein.Controller;

import com.frankenstein.frankeinstein.Business.QR_MenuBusinness;
import com.frankenstein.frankeinstein.entity.QR_Menu;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/qr_menu")
public class QR_MenuController {

    private final QR_MenuBusinness qrMenuBusinness;


    @PostMapping("/mesa/{idMesa}")
    public ResponseEntity<QR_Menu> crearQRParaMesa(@PathVariable Long idMesa) {
        try {
            QR_Menu qrMenu = qrMenuBusinness.crearQRParaMesa(idMesa);
            return ResponseEntity.status(HttpStatus.CREATED).body(qrMenu);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @GetMapping("/{qrMenuId}/imagen")
    public ResponseEntity<byte[]> obtenerImagenQR(@PathVariable Long qrMenuId) {
        try {
            byte[] qrImage = qrMenuBusinness.obtenerImagenQR(qrMenuId);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_PNG);
            headers.setContentDispositionFormData("attachment", "qr-mesa-" + qrMenuId + ".png");

            return new ResponseEntity<>(qrImage, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    @GetMapping("/{qrMenuId}/base64")
    public ResponseEntity<String> obtenerQRBase64(@PathVariable Long qrMenuId) {
        try {
            byte[] qrImage = qrMenuBusinness.obtenerImagenQR(qrMenuId);
            String base64 = java.util.Base64.getEncoder().encodeToString(qrImage);
            return ResponseEntity.ok("data:image/png;base64," + base64);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PatchMapping("/{qrMenuId}/desactivar")
    public ResponseEntity<Void> desactivarQR(@PathVariable Long qrMenuId) {
        try {
            qrMenuBusinness.desactivarQR(qrMenuId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    @PatchMapping("/{qrMenuId}/activar")
    public ResponseEntity<Void> activarQR(@PathVariable Long qrMenuId) {
        try {
            qrMenuBusinness.activarQR(qrMenuId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    @GetMapping("/{qrMenuId}")
    public ResponseEntity<QR_Menu> obtenerQRPorId(@PathVariable Long qrMenuId) {
        try {
            QR_Menu qrMenu = qrMenuBusinness.obtenerQRPorId(qrMenuId);
            return ResponseEntity.ok(qrMenu);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<QR_Menu>> listarTodos() {
        List<QR_Menu> qrMenus = qrMenuBusinness.listarTodos();
        return ResponseEntity.ok(qrMenus);
    }


    @GetMapping("/activos")
    public ResponseEntity<List<QR_Menu>> listarActivos() {
        List<QR_Menu> qrMenus = qrMenuBusinness.listarActivos();
        return ResponseEntity.ok(qrMenus);
    }
}