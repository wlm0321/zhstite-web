/*    */ package WEB.com.insigma.siis.local.webservice.dto.getapppayinfo;
/*    */ 
/*    */ import com.insigma.siis.local.webservice.dto.alluse.ParamDTO;
/*    */ import com.insigma.siis.local.webservice.dto.getapppayinfo.RootResponseDTO;
/*    */ import com.insigma.siis.local.webservice.util.JXUtil;
/*    */ 
/*    */ public class Test
/*    */ {
/*    */   public static void main(String[] args) throws Exception {
/* 10 */     String sendinfo = "";
/* 11 */     sendinfo = String.valueOf(sendinfo) + "<?xml version=\"1.0\" encoding=\"utf-8\"?>";
/* 12 */     sendinfo = String.valueOf(sendinfo) + "<ROOT>";
/* 13 */     sendinfo = String.valueOf(sendinfo) + "  <IS_SUCCESS CODE=\"00\">鎴愬姛</IS_SUCCESS>";
/* 14 */     sendinfo = String.valueOf(sendinfo) + "  <ERRMSG>閿欒璇存槑</ERRMSG>";
/* 15 */     sendinfo = String.valueOf(sendinfo) + "  <REQUEST>";
/* 16 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYERSFZ\">330702198903021241</PARAM>";
/* 17 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYERMOBILE\">13263437648</PARAM>";
/* 18 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYEREMAIL\">14567536@qq.com</PARAM>";
/* 19 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYERDEFINE1\">鍝堝搱</PARAM>";
/* 20 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"PAYERDEFINE2\">鍛靛懙</PARAM>";
/* 21 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"ENTERCODE\">330799002</PARAM>";
/* 22 */     sendinfo = String.valueOf(sendinfo) + "    <PARAM NAME=\"REGICODE\">330799</PARAM>";
/* 23 */     sendinfo = String.valueOf(sendinfo) + "  </REQUEST>";
/* 24 */     sendinfo = String.valueOf(sendinfo) + "</ROOT>";
/*    */ 
/*    */ 
/*    */     
/* 28 */     String send = "<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"yes\"?><ROOT><ERRMSG></ERRMSG><IS_SUCCESS CODE=\"00\">鎴愬姛</IS_SUCCESS><REQUEST><PARAM NAME=\"NOTICENO\">3307010082017812918858</PARAM><PARAM NAME=\"YWCODE\"></PARAM><PARAM NAME=\"CHANNELNO\">330701008</PARAM><PARAM NAME=\"ORIGINALNOTICENO\">2017812918858</PARAM></REQUEST><RESPONSE><RESULT><DETAIL><CHANNELNO>330701008</CHANNELNO><ENTERCODE>323809</ENTERCODE><ENTERNAME>閲戝崕甯傜ぞ浼氫繚闄╀簨涓氱鐞嗗眬</ENTERNAME><EXPIREDPAYDATE>20170630</EXPIREDPAYDATE><EXPIREDPAYTIME>235959</EXPIREDPAYTIME><FJ1>鍏朵粬鍗曚綅</FJ1><FJ2>鍏朵粬鍗曚綅</FJ2><FJ3>绀句繚鍗″埗鍗￠摱琛?/FJ3><FJ4>绀句繚鍗￠摱琛屽笎鍙?/FJ4><FJ5>缂磋垂骞村害</FJ5><FJCONTENT1>娌欑晥涔?/FJCONTENT1><FJCONTENT2>涔屼簯鏉?/FJCONTENT2><FJCONTENT3>-</FJCONTENT3><FJCONTENT4>-</FJCONTENT4><FJCONTENT5>2017</FJCONTENT5><ISCOUNTOVERDUE>0</ISCOUNTOVERDUE><ISTRUENAME>0</ISTRUENAME><MAKEDATE>20170601</MAKEDATE><MAKETIME>113733</MAKETIME><NOTICEDIS>6</NOTICEDIS><NOTICENO>3307010082017812918858</NOTICENO><ORIGINALNOTICENO>2017812918858</ORIGINALNOTICENO><PAYER>闄堟澗浣?/PAYER><PAYERSFZ>330721196105025110</PAYERSFZ><PRINTINFO></PRINTINFO><PROJECT><BELONGCHITCODE>04601347</BELONGCHITCODE><BELONGCHITNAME>鍩庝埂灞呮皯缂寸撼鐨勫熀鏈尰鐤椾繚闄╁熀閲?/BELONGCHITNAME><CHARGESTANDARD>300</CHARGESTANDARD><CHCOUNT>1</CHCOUNT><CHITCODE>04601347</CHITCODE><CHITNAME>鍩庝埂灞呮皯缂寸撼鐨勫熀鏈尰鐤椾繚闄╁熀閲?/CHITNAME><CHMONEY>300</CHMONEY><ISEXISTSOVERDUE>0</ISEXISTSOVERDUE><MAXPAYMENT></MAXPAYMENT><METRICUNIT>浜烘皯甯?/METRICUNIT><PAYMENTRADIO></PAYMENTRADIO><STARTCALCDATE></STARTCALCDATE></PROJECT><REGICODE>330700</REGICODE><TOTALMONEY>300</TOTALMONEY><YWCODE></YWCODE></DETAIL></RESULT></RESPONSE></ROOT>";
/* 29 */     RootResponseDTO root = (RootResponseDTO)JXUtil.jxInParse(
/* 30 */         "application/xml", send, RootResponseDTO.class);
/*    */     
/* 32 */     System.out.println("XML杞崲瀵硅薄鐨勭粨鏋滐細");
/* 33 */     for (int i = 0; i < root.getREQUEST().getPARAM().size(); i++) {
/* 34 */       ParamDTO param = root.getREQUEST().getPARAM().get(i);
/* 35 */       System.out.println("name:" + param.getNAME() + ",value:" + param.getVALUE());
/*    */     } 
/*    */     
/* 38 */     System.out.println("瀵硅薄杞崲XML鐨勭粨鏋滐細");
/* 39 */     System.out.println(JXUtil.jxOutPackage("application/xml", root));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\dto\getapppayinfo\Test.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
