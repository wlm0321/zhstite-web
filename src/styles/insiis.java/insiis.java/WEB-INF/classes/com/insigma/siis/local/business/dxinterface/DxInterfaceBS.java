/*     */ package WEB.com.insigma.siis.local.business.dxinterface;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.dxinterface.DxDTO;
/*     */ import com.insigma.siis.local.business.dxinterface.entity.Dxtradelog;
/*     */ import com.insigma.siis.local.business.dxinterface.wsclient.SMSService;
/*     */ import com.insigma.siis.local.business.dxinterface.wsclient.SMSWebService;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Iterator;
/*     */ import javax.sql.rowset.serial.SerialException;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DxInterfaceBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static void main(String[] args) throws AppException, SerialException, SQLException {
/*  26 */     SMSService service = new SMSService();
/*  27 */     SMSWebService server = service.getSMSWebServicePort();
/*  28 */     Integer receiveinfo = server.sendSms(Long.parseLong("201905180752"), "9CC20B5C51896581", "18057306570", "鐭俊鍐呭娴嬭瘯", Long.valueOf(Long.parseLong("1558342192800")), "1");
/*     */     
/*  30 */     System.out.println(receiveinfo);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void plcbdx_server(Long aaz002) throws AppException, SerialException, SQLException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     SQLQuery query = sess.createSQLQuery("select distinct d.aac003, f.aab004, e.mobile_no,to_char(sysdate,'mm') y,to_char(sysdate,'dd') r from ae02 a,aa50 b,ac22 c,ac01 d,ae10 f, (select * from SB_QZSR_CARD_MOBILE where (cert_no, xh) in (select cert_no, max(xh) from SB_QZSR_CARD_MOBILE where clbz = 1 group by cert_no)) e where a.aaz002 = b.aaz002 and c.aac001 = d.aac001 and b.aaz309 = 'AC22' and b.aaz308 = c.aaz308 and c.aaz001 = f.aaz001 and d.aae135 = e.cert_no(+) and a.aaa121  in ('A20002','A20052') and c.aae140 in ('10', '20') and a.aaz002 =:aaz002 ");
/*     */ 
/*     */ 
/*     */     
/*  45 */     query.setLong("aaz002", aaz002.longValue());
/*  46 */     Iterator<Object[]> ite = query.list().iterator();
/*  47 */     while (ite.hasNext()) {
/*  48 */       Object[] obj = ite.next();
/*  49 */       DxDTO dxdto = new DxDTO();
/*  50 */       dxdto.setPhonenums((obj[2] == null) ? "" : obj[2].toString());
/*  51 */       dxdto.setAac003((obj[0] == null) ? "" : obj[0].toString());
/*  52 */       dxdto.setAab004((obj[1] == null) ? "" : obj[1].toString());
/*  53 */       dxdto.setMouth((obj[3] == null) ? "" : obj[3].toString());
/*  54 */       dxdto.setDay((obj[4] == null) ? "" : obj[4].toString());
/*  55 */       dxdto.setDxcontent("12333锛绘俯棣ㄦ彁閱掞冀锛? + dxdto.getAac003() + "鍚屽織锛? + dxdto.getAab004() + "宸插湪" + dxdto.getMouth() + "鏈? + dxdto.getDay() + "鏃ヤ负鎮ㄥ姙鐞嗕簡绀句細淇濋櫓鍙備繚鐧昏鎵嬬画銆傦紙甯傜ぞ淇濅簨鍔′腑蹇冿級銆?);
/*  56 */       System.out.print(dxdto.getDxcontent());
/*  57 */       com.insigma.siis.local.business.dxinterface.DxInterfaceBS dxbs = new com.insigma.siis.local.business.dxinterface.DxInterfaceBS();
/*  58 */       dxbs.Dx_mainService("330499", dxdto.getPhonenums(), dxdto.getDxcontent(), SysUtil.getCacheCurrentUser().getUser().getUsername(), aaz002);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void pltbdx_server(Long aaz002) throws AppException, SerialException, SQLException {
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     SQLQuery query = sess.createSQLQuery("select distinct  e.aac003, g.aab004, f.mobile_no,to_char(sysdate,'mm') y,to_char(sysdate,'dd') r from ae02 a, aa50 b, ac05 c, ea31 d,ac01 e,ae10 g, (select * from SB_QZSR_CARD_MOBILE where (cert_no, xh) in (select cert_no, max(xh) from SB_QZSR_CARD_MOBILE where clbz = 1 group by cert_no)) f where a.aaz002 = b.aaz002 and b.aaz309 = 'AC05' and a.aaa121 in ('A20007','A20053') and d.aac001 = e.aac001 and b.aaz308 = c.aaz308 and c.aaz159 = d.aaz159 and c.aaz157 = d.aaz157 /*and c.aaz308 = d.aaz308*/ and d.aaz001 = g.aaz001 and e.aae135 = f.cert_no(+) and d.aae140 in (10, 20) and a.aaz002 =:aaz002 ");
/*     */ 
/*     */ 
/*     */     
/*  72 */     query.setLong("aaz002", aaz002.longValue());
/*  73 */     Iterator<Object[]> ite = query.list().iterator();
/*  74 */     while (ite.hasNext()) {
/*  75 */       Object[] obj = ite.next();
/*  76 */       DxDTO dxdto = new DxDTO();
/*  77 */       dxdto.setPhonenums((obj[2] == null) ? "" : obj[2].toString());
/*  78 */       dxdto.setAac003((obj[0] == null) ? "" : obj[0].toString());
/*  79 */       dxdto.setAab004((obj[1] == null) ? "" : obj[1].toString());
/*  80 */       dxdto.setMouth((obj[3] == null) ? "" : obj[3].toString());
/*  81 */       dxdto.setDay((obj[4] == null) ? "" : obj[4].toString());
/*  82 */       dxdto.setDxcontent("12333锛绘俯棣ㄦ彁閱掞冀锛? + dxdto.getAac003() + "鍚屽織锛? + dxdto.getAab004() + "宸插湪" + dxdto.getMouth() + "鏈? + dxdto.getDay() + "鏃ヤ负鎮ㄥ姙鐞嗕簡绀句細淇濋櫓鍋滄鍙備繚鎵嬬画锛屽闇€鎺ョ画鐨勶紝璇峰敖鏃╁埌鏂板弬淇濆湴鍔炵悊銆傦紙甯傜ぞ淇濅簨鍔′腑蹇冿級");
/*  83 */       System.out.print(dxdto.getDxcontent());
/*  84 */       com.insigma.siis.local.business.dxinterface.DxInterfaceBS dxbs = new com.insigma.siis.local.business.dxinterface.DxInterfaceBS();
/*  85 */       dxbs.Dx_mainService("330499", dxdto.getPhonenums(), dxdto.getDxcontent(), SysUtil.getCacheCurrentUser().getUser().getUsername(), aaz002);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void wssbcb_server(Long aaz002) throws AppException, SerialException, SQLException {
/*  94 */     HBSession sess = HBUtil.getHBSession();
/*  95 */     SQLQuery query = sess.createSQLQuery("select distinct d.aac003, e.aab004, f.mobile_no,to_char(sysdate,'mm') y,to_char(sysdate,'dd') r from ae02 a, aa50 b, ac22 c,ac01 d,ae10 e, (select * from SB_QZSR_CARD_MOBILE where (cert_no, xh) in (select cert_no, max(xh) from SB_QZSR_CARD_MOBILE where clbz = 1 group by cert_no)) f where a.aaz002 = b.aaz002 and b.aaz308 = c.aaz308 and c.aac001 = d.aac001 and c.aaz001 = e.aaz001 and d.aae135 = f.cert_no(+) and a.aaa121 in ('A40003','A40008') and c.aae140 in (10,20) and a.aaz002 =:aaz002");
/*     */ 
/*     */     
/*  98 */     query.setLong("aaz002", aaz002.longValue());
/*  99 */     Iterator<Object[]> ite = query.list().iterator();
/* 100 */     while (ite.hasNext()) {
/* 101 */       Object[] obj = ite.next();
/* 102 */       DxDTO dxdto = new DxDTO();
/* 103 */       dxdto.setPhonenums((obj[2] == null) ? "" : obj[2].toString());
/* 104 */       dxdto.setAac003((obj[0] == null) ? "" : obj[0].toString());
/* 105 */       dxdto.setAab004((obj[1] == null) ? "" : obj[1].toString());
/* 106 */       dxdto.setMouth((obj[3] == null) ? "" : obj[3].toString());
/* 107 */       dxdto.setDay((obj[4] == null) ? "" : obj[4].toString());
/* 108 */       dxdto.setDxcontent("12333锛绘俯棣ㄦ彁閱掞冀锛? + dxdto.getAac003() + "鍚屽織锛? + dxdto.getAab004() + "宸插湪" + dxdto.getMouth() + "鏈? + dxdto.getDay() + "鏃ヤ负鎮ㄥ姙鐞嗕簡绀句細淇濋櫓鍙備繚鐧昏鎵嬬画銆傦紙甯傜ぞ淇濅簨鍔′腑蹇冿級銆?);
/* 109 */       System.out.print(dxdto.getDxcontent());
/* 110 */       com.insigma.siis.local.business.dxinterface.DxInterfaceBS dxbs = new com.insigma.siis.local.business.dxinterface.DxInterfaceBS();
/* 111 */       dxbs.Dx_mainService("330499", dxdto.getPhonenums(), dxdto.getDxcontent(), SysUtil.getCacheCurrentUser().getUser().getUsername(), aaz002);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void wssbtb_server(Long aaz002) throws AppException, SerialException, SQLException {
/* 119 */     HBSession sess = HBUtil.getHBSession();
/* 120 */     SQLQuery query = sess.createSQLQuery("select distinct  e.aac003, g.aab004, f.mobile_no,to_char(sysdate,'mm') y,to_char(sysdate,'dd') r from ae02 a, aa50 b, ac05 c, ea31 d,ac01 e,ae10 g, (select * from SB_QZSR_CARD_MOBILE where (cert_no, xh) in (select cert_no, max(xh) from SB_QZSR_CARD_MOBILE where clbz = 1 group by cert_no)) f where a.aaz002 = b.aaz002 and b.aaz309 = 'AC05' and a.aaa121 in ('A40004') and d.aac001 = e.aac001 and b.aaz308 = c.aaz308 and c.aaz159 = d.aaz159 and c.aaz157 = d.aaz157 /*and c.aaz308 = d.aaz308*/ and d.aaz001 = g.aaz001 and e.aae135 = f.cert_no(+) and d.aae140 in (10, 20) and a.aaz002 =:aaz002 ");
/*     */ 
/*     */ 
/*     */     
/* 124 */     query.setLong("aaz002", aaz002.longValue());
/* 125 */     Iterator<Object[]> ite = query.list().iterator();
/* 126 */     while (ite.hasNext()) {
/* 127 */       Object[] obj = ite.next();
/* 128 */       DxDTO dxdto = new DxDTO();
/* 129 */       dxdto.setPhonenums((obj[2] == null) ? "" : obj[2].toString());
/* 130 */       dxdto.setAac003((obj[0] == null) ? "" : obj[0].toString());
/* 131 */       dxdto.setAab004((obj[1] == null) ? "" : obj[1].toString());
/* 132 */       dxdto.setMouth((obj[3] == null) ? "" : obj[3].toString());
/* 133 */       dxdto.setDay((obj[4] == null) ? "" : obj[4].toString());
/* 134 */       dxdto.setDxcontent("12333锛绘俯棣ㄦ彁閱掞冀锛? + dxdto.getAac003() + "鍚屽織锛? + dxdto.getAab004() + "宸插湪" + dxdto.getMouth() + "鏈? + dxdto.getDay() + "鏃ヤ负鎮ㄥ姙鐞嗕簡绀句細淇濋櫓鍋滄鍙備繚鎵嬬画锛屽闇€鎺ョ画鐨勶紝璇峰敖鏃╁埌鏂板弬淇濆湴鍔炵悊銆傦紙甯傜ぞ淇濅簨鍔′腑蹇冿級");
/* 135 */       System.out.print(dxdto.getDxcontent());
/* 136 */       com.insigma.siis.local.business.dxinterface.DxInterfaceBS dxbs = new com.insigma.siis.local.business.dxinterface.DxInterfaceBS();
/* 137 */       dxbs.Dx_mainService("330499", dxdto.getPhonenums(), dxdto.getDxcontent(), SysUtil.getCacheCurrentUser().getUser().getUsername(), aaz002);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int Dx_mainService(String aaa027, String phonenums, String dxcontent, String aae011, Long aaz002) throws AppException, SerialException, SQLException {
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     String sql = "select a.aaa005 from Aa01 a where aaa001='DXFSKG'";
/* 156 */     String dxkg = sess.createSQLQuery(sql).uniqueResult().toString();
/* 157 */     Integer result = Integer.valueOf(-1);
/*     */     
/* 159 */     String tradeseq = HBUtil.getSequence("SEQ_TRADESEQ");
/* 160 */     Dxtradelog dxlog = new Dxtradelog();
/* 161 */     dxlog.setTradeseq(Long.valueOf(tradeseq));
/* 162 */     dxlog.setAaa027(aaa027);
/* 163 */     dxlog.setPhonenums(phonenums);
/* 164 */     dxlog.setDxcontent(dxcontent);
/* 165 */     dxlog.setDxtime(Long.valueOf(System.currentTimeMillis()));
/* 166 */     dxlog.setAae011(aae011);
/* 167 */     dxlog.setAae036((new SysCal()).getSysdate());
/* 168 */     dxlog.setFlag("1");
/* 169 */     dxlog.setAaz002(aaz002);
/* 170 */     sess.save(dxlog);
/* 171 */     if ("1".equals(dxkg) && phonenums.length() == 11) {
/* 172 */       SMSService service = new SMSService();
/* 173 */       SMSWebService server = service.getSMSWebServicePort();
/* 174 */       result = server.sendSms(dxlog.getTradeseq().longValue(), "9CC20B5C51896581", dxlog.getPhonenums(), dxlog.getDxcontent(), dxlog.getDxtime(), "1");
/*     */ 
/*     */       
/* 177 */       Dxtradelog dxlognew = new Dxtradelog();
/* 178 */       dxlognew = (Dxtradelog)sess.createQuery("from Dxtradelog where tradeseq='" + tradeseq + "'").uniqueResult();
/*     */       
/* 180 */       dxlognew.setFsbz(result.toString());
/* 181 */       dxlognew.setFsdate((new SysCal()).getSysdate());
/* 182 */       sess.update(dxlognew);
/*     */     } 
/*     */ 
/*     */     
/* 186 */     return result.intValue();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dxinterface\DxInterfaceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
