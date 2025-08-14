package data;

import util.DataRandom;

public class XmlBuilder {

    public static String AES_CHECKIN(String idCompany, String idBranch, String user, String pwd, String merchant,
                                     String reference, String name, String number, String expMonth, String expYear,
                                     String cvv, String amount, String currency, String type, String room) {

        StringBuilder xml = new StringBuilder();

        String randReference = reference.equals("#dt_random#") ? DataRandom.randReferencia(10) : reference;
        String randName = name.equals("#dt_random#") ? DataRandom.getRandomName() : name;
        String randNumber = number.equals("#dt_random#") ? DataRandom.getRandomCardNumber(type) : number;
        String randExpMonth = expMonth.equals("#dt_random#") ? DataRandom.randNumeroFexp(1, 12) : expMonth;
        String randExpYear = expYear.equals("#dt_random#") ? DataRandom.randNumeroFexp(23, 33) : expYear;
        String randCvv = cvv.equals("#dt_random#") ? DataRandom.randNumeroCvv(type) : cvv;
        String randAmount = amount.equals("#dt_random#") ? DataRandom.randMonto(1, 49999) : amount;
        String randRoom = room.equals("#dt_random#") ? DataRandom.generarNumeroDepto(6) : room;

        xml.append("<VMCAMEXMCHECKIN>\r\n");
        xml.append("<business>\r\n");
        xml.append("<id_company>"+idCompany.trim()+"</id_company>\r\n");
        xml.append("<id_branch>"+idBranch.trim()+"</id_branch>\r\n");
        xml.append("<country>MEX</country>\r\n");
        xml.append("<user>"+user.trim()+"</user>\r\n");
        xml.append("<pwd>"+pwd.trim()+"</pwd>\r\n");
        xml.append("</business>\r\n");
        xml.append("<transacction>\r\n");
        xml.append("<merchant>"+merchant.trim()+"</merchant>\r\n");
        xml.append("<reference>"+randReference.trim()+"</reference>\r\n");
        xml.append("<tp_operation>12</tp_operation>\r\n");
        xml.append("<creditcard>\r\n");
        xml.append("<crypto>0</crypto>\r\n");
        xml.append("<type>"+type.trim()+"</type>\r\n");
        xml.append("<name>"+randName.trim()+"</name>\r\n");
        xml.append("<number>"+randNumber.trim()+"</number>\r\n");
        xml.append("<expmonth>"+randExpMonth.trim()+"</expmonth>\r\n");
        xml.append("<expyear>"+randExpYear.trim()+"</expyear>\r\n");
        xml.append("<cvv-csc>"+randCvv.trim()+"</cvv-csc>\r\n");
        xml.append("</creditcard>\r\n");
        xml.append("<amount>"+randAmount.trim()+"</amount>\r\n");
        xml.append("<currency>"+currency.trim()+"</currency>\r\n");
        xml.append("<usrtransacction>USRTRX01</usrtransacction>\r\n");
        xml.append("<room>"+randRoom.trim()+"</room>\r\n");
        xml.append("<version>AUTOMATIZACION 1.0</version>\r\n");
        xml.append("</transacction>\r\n");
        xml.append("</VMCAMEXMCHECKIN>");

        // 🔽 Agrega aquí la impresión automática del XML generado
        String resultado = xml.toString().trim();
        System.out.println("📝 XML generado en claro:\n" + resultado);

        return resultado;
    }

}
