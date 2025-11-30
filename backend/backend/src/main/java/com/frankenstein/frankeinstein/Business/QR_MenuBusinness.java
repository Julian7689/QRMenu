package com.frankenstein.frankeinstein.Business;

import com.frankenstein.frankeinstein.Repository.QR_MenuRepository;
import com.frankenstein.frankeinstein.Service.QR_MenuService;
import com.frankenstein.frankeinstein.entity.QR_Menu;
import com.frankenstein.frankeinstein.utils.QRCodeGenerator;
import com.google.zxing.WriterException;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Component
public class QR_MenuBusinness {

    private final QR_MenuService qrMenuService;
    private final QR_MenuRepository qrMenuRepository;

    public QR_MenuBusinness(QR_MenuService qrMenuService, QR_MenuRepository qrMenuRepository) {
        this.qrMenuService = qrMenuService;
        this.qrMenuRepository = qrMenuRepository;
    }

    public QR_Menu crearQRParaMesa(Long idMesa) throws WriterException, IOException {
        try {

            String codigoUnico = UUID.randomUUID().toString();


            String urlQR = "https://frankenstein.com/menu?mesaId=" + idMesa + "&qr=" + codigoUnico;


            byte[] qrImageBytes = QRCodeGenerator.getQRCodeImage(urlQR, 300, 300);


            String qrBase64 = Base64.getEncoder().encodeToString(qrImageBytes);


            QR_Menu qrMenu = new QR_Menu();
            qrMenu.setCodigoQR(codigoUnico);
            qrMenu.setMesaNumero(String.valueOf(idMesa));
            qrMenu.setActivo(true);


            return qrMenuService.create(qrMenu);

        } catch (Exception e) {
            throw new RuntimeException("Error creando el QR para la mesa", e);
        }
    }

    public byte[] obtenerImagenQR(Long qrMenuId) throws WriterException, IOException {
        QR_Menu qrMenu = qrMenuService.getById(qrMenuId);

        String urlQR = "https://tudominio.com/menu?mesa=" + qrMenu.getMesaNumero()
                + "&qr=" + qrMenu.getCodigoQR();

        return QRCodeGenerator.getQRCodeImage(urlQR, 300, 300);
    }

    public void desactivarQR(Long qrMenuId) {
        QR_Menu qrMenu = qrMenuService.getById(qrMenuId);
        qrMenu.setActivo(false);
        qrMenuService.update(qrMenu);
    }

    public void activarQR(Long qrMenuId) {
        QR_Menu qrMenu = qrMenuService.getById(qrMenuId);
        qrMenu.setActivo(true);
        qrMenuService.update(qrMenu);
    }

    public QR_Menu obtenerQRPorId(Long qrMenuId) {
        return qrMenuService.getById(qrMenuId);
    }

    public List<QR_Menu> listarTodos() {
        return qrMenuService.getAll();
    }

    public List<QR_Menu> listarActivos() {
        return qrMenuRepository.findByActivoTrue();
    }
}