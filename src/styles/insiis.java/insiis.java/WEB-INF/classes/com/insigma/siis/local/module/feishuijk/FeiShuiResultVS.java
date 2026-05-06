/*     */ package WEB.com.insigma.siis.local.module.feishuijk;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.module.feishuijk.DuiZhangDTO;
/*     */ import com.insigma.siis.local.module.feishuijk.FeiShuiSendDTO;
/*     */ import com.insigma.siis.local.module.feishuijk.FeiShuiZhishouDTO;
/*     */ import com.insigma.siis.local.module.feishuijk.FeishuiDTO;
/*     */ import com.insigma.siis.local.module.feishuijk.FeishuiDanweiDTO;
/*     */ import com.insigma.siis.local.webservice.CZCollectionTradeLogBS;
/*     */ import com.insigma.siis.local.webservice.CZCollectionTradeService;
/*     */ import com.insigma.siis.local.webservice.dto.alluse.ParamDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getbasicinfo.DetailDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getbasicinfo.ProjectDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getbasicinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.DetailDTO;
/*     */ import com.insigma.siis.local.webservice.dto.getsearchpayinfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.dto.setrefundInfo.RootResponseDTO;
/*     */ import com.insigma.siis.local.webservice.util.FTPUtil;
/*     */ import com.insigma.siis.local.webservice.util.JXUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FeiShuiResultVS
/*     */   extends VSSupport
/*     */ {
/*     */   public FeishuiDTO getDataDictionary(String YWDH) throws Exception {
/*  37 */     String NOTICENO = "330401003" + YWDH;
/*  38 */     String CHANNELNO = "330401003";
/*  39 */     String ORIGINALNOTICENO = YWDH;
/*  40 */     String YWCODE = null;
/*     */     
/*  42 */     String sendxml = "";
/*  43 */     sendxml = String.valueOf(sendxml) + "<?xml version=\"1.0\" encoding=\"utf-8\" ?>";
/*  44 */     sendxml = String.valueOf(sendxml) + "<ROOT>";
/*  45 */     sendxml = String.valueOf(sendxml) + "\t<REQUEST>";
/*  46 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"NOTICENO\">" + NOTICENO + "</PARAM>";
/*  47 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"CHANNELNO\">" + CHANNELNO + "</PARAM>";
/*  48 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"ORIGINALNOTICENO\">" + ORIGINALNOTICENO + 
/*  49 */       "</PARAM>";
/*     */     
/*  51 */     sendxml = String.valueOf(sendxml) + "     </REQUEST>";
/*  52 */     sendxml = String.valueOf(sendxml) + " \t <RESPONSE>";
/*  53 */     sendxml = String.valueOf(sendxml) + "\t </RESPONSE>";
/*  54 */     sendxml = String.valueOf(sendxml) + "</ROOT>";
/*     */     
/*  56 */     CZCollectionTradeService tradeservice = new CZCollectionTradeService();
/*  57 */     String receiveinfo = tradeservice.GetSearchPay_Info(sendxml);
/*     */     
/*  59 */     RootResponseDTO root = 
/*  60 */       (RootResponseDTO)JXUtil.jxInParse(
/*  61 */         "application/xml", 
/*  62 */         receiveinfo, 
/*  63 */         RootResponseDTO.class);
/*  64 */     FeishuiDTO feishuidto = new FeishuiDTO();
/*  65 */     if (root.getIS_SUCCESS().getCODE().equals("00")) {
/*  66 */       DetailDTO detaildto = root
/*  67 */         .getRESPONSE().getRESULT().getDETAIL();
/*     */       
/*  69 */       feishuidto.setNoticeno(detaildto.getNOTICENO());
/*  70 */       for (int i = 0; i < root.getREQUEST().getPARAM().size(); i++) {
/*  71 */         ParamDTO parmdto = root
/*  72 */           .getREQUEST().getPARAM().get(i);
/*  73 */         if (parmdto.getNAME().equals("CHANNELNO")) {
/*  74 */           feishuidto.setChannelno(parmdto.getVALUE());
/*     */         }
/*  76 */         if (parmdto.getNAME().equals("ORIGINALNOTICENO")) {
/*  77 */           feishuidto.setOriginalnoticeno(parmdto.getVALUE());
/*     */         }
/*     */       } 
/*  80 */       feishuidto.setCheckcode(detaildto.getCHECKCODE());
/*  81 */       feishuidto.setPaylistno(detaildto.getPAYLISTNO());
/*  82 */       feishuidto.setPayno(detaildto.getPAYNO());
/*  83 */       feishuidto.setCertificateno(detaildto.getCERTIFICATENO());
/*  84 */       feishuidto.setYwcode(detaildto.getYWCODE());
/*  85 */       feishuidto.setTradecode(detaildto.getTRADECODE());
/*  86 */       feishuidto.setTradename(detaildto.getTRADENAME());
/*  87 */       feishuidto.setWaycode(detaildto.getWAYCODE());
/*  88 */       feishuidto.setWayname(detaildto.getWAYNAME());
/*  89 */       feishuidto.setTradeno(detaildto.getTRADENO());
/*  90 */       feishuidto.setTradedate(detaildto.getTRADEDATE());
/*  91 */       feishuidto.setPaymoney(Double.valueOf(Double.parseDouble(detaildto.getPAYMONEY())));
/*  92 */       feishuidto.setPaydate(Long.valueOf(Long.parseLong(detaildto.getPAYDATE())));
/*  93 */       feishuidto.setPaytime(Long.valueOf(Long.parseLong(detaildto.getPAYTIME())));
/*     */ 
/*     */ 
/*     */       
/*  97 */       String payinfo = "";
/*  98 */       payinfo = String.valueOf(payinfo) + "<?xml version=\"1.0\" encoding=\"GBK\"?>";
/*  99 */       payinfo = String.valueOf(payinfo) + "<ROOT>";
/* 100 */       payinfo = String.valueOf(payinfo) + "  <REQUEST>";
/* 101 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"NOTICENO\">" + feishuidto.getNoticeno() + "</PARAM>";
/* 102 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"CHANNELNO\">" + feishuidto.getChannelno() + "</PARAM>";
/* 103 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"ORIGINALNOTICENO\">" + feishuidto.getOriginalnoticeno() + "</PARAM>";
/* 104 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"PAYLISTNO\">" + feishuidto.getPaylistno() + "</PARAM>";
/* 105 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"PAYNO\">" + feishuidto.getPayno() + "</PARAM>";
/* 106 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"CERTIFICATENO\">" + feishuidto.getCertificateno() + "</PARAM>";
/* 107 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"YWCODE\">" + feishuidto.getYwcode() + "</PARAM>";
/* 108 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"TRADECODE\">" + feishuidto.getTradecode() + "</PARAM>";
/* 109 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"TRADENAME\">" + feishuidto.getTradename() + "</PARAM>";
/* 110 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"TRADENO\">" + feishuidto.getTradeno() + "</PARAM>";
/* 111 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"TRADEDATE\">" + feishuidto.getTradedate() + "</PARAM>";
/* 112 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"CHECKCODE\">" + feishuidto.getCheckcode() + "</PARAM>";
/* 113 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"PAYMONEY\">" + feishuidto.getPaymoney() + "</PARAM>";
/* 114 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"PAYDATE\">" + feishuidto.getPaydate() + "</PARAM>";
/* 115 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"PAYTIME\">" + feishuidto.getPaytime() + "</PARAM>";
/* 116 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"WAYCODE\">" + feishuidto.getWaycode() + "</PARAM>";
/* 117 */       payinfo = String.valueOf(payinfo) + "       <PARAM NAME=\"WAYNAME\">" + feishuidto.getWayname() + "</PARAM>";
/* 118 */       payinfo = String.valueOf(payinfo) + "  </REQUEST>";
/* 119 */       payinfo = String.valueOf(payinfo) + " <RESPONSE>";
/* 120 */       payinfo = String.valueOf(payinfo) + "  <RESULT>";
/* 121 */       payinfo = String.valueOf(payinfo) + "   <DETAIL></DETAIL>";
/* 122 */       payinfo = String.valueOf(payinfo) + "  </RESULT>";
/* 123 */       payinfo = String.valueOf(payinfo) + " </RESPONSE>";
/* 124 */       payinfo = String.valueOf(payinfo) + "</ROOT>";
/* 125 */       System.out.println(payinfo);
/* 126 */       CZCollectionTradeService czdzbs = new CZCollectionTradeService();
/* 127 */       String meg = czdzbs.GetPay_Info(payinfo);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 132 */       throw new AppException(root.getERRMSG());
/*     */     } 
/* 134 */     return feishuidto;
/*     */   }
/*     */   
/*     */   public FeiShuiSendDTO getFeiShuiSend(String YWDH) throws Exception {
/* 138 */     String NOTICENO = "330401003" + YWDH;
/* 139 */     String CHANNELNO = "330401003";
/* 140 */     String ORIGINALNOTICENO = YWDH;
/* 141 */     String YWCODE = null;
/*     */     
/* 143 */     String sendxml = "";
/* 144 */     sendxml = String.valueOf(sendxml) + "<?xml version=\"1.0\" encoding=\"utf-8\" ?>";
/* 145 */     sendxml = String.valueOf(sendxml) + "<ROOT>";
/* 146 */     sendxml = String.valueOf(sendxml) + "\t<REQUEST>";
/* 147 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"NOTICENO\">" + NOTICENO + "</PARAM>";
/* 148 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"CHANNELNO\">" + CHANNELNO + "</PARAM>";
/* 149 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"ORIGINALNOTICENO\">" + ORIGINALNOTICENO + 
/* 150 */       "</PARAM>";
/* 151 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"YWCODE\">" + YWCODE + "</PARAM>";
/* 152 */     sendxml = String.valueOf(sendxml) + "     </REQUEST>";
/* 153 */     sendxml = String.valueOf(sendxml) + " \t <RESPONSE>";
/* 154 */     sendxml = String.valueOf(sendxml) + "\t </RESPONSE>";
/* 155 */     sendxml = String.valueOf(sendxml) + "</ROOT>";
/*     */     
/* 157 */     CZCollectionTradeService tradeservice = new CZCollectionTradeService();
/* 158 */     String receiveinfo = tradeservice.SetReFund_Info(sendxml);
/*     */ 
/*     */     
/* 161 */     RootResponseDTO root = 
/* 162 */       (RootResponseDTO)JXUtil.jxInParse(
/* 163 */         "application/xml", 
/* 164 */         receiveinfo, 
/* 165 */         RootResponseDTO.class);
/*     */     
/* 167 */     FeiShuiSendDTO feishuisenddto = new FeiShuiSendDTO();
/* 168 */     feishuisenddto.setIS_SUCCESS(root.getIS_SUCCESS().getCODE());
/*     */     
/* 170 */     feishuisenddto.setERRMSG(root.getERRMSG());
/*     */     
/* 172 */     String Originalnoticeno = "";
/*     */     
/* 174 */     if (root.getIS_SUCCESS().getCODE().equals("00")) {
/* 175 */       feishuisenddto.setERRMSG("閫€娆炬垚鍔燂紒");
/* 176 */       for (int i = 0; i < root.getREQUEST().getPARAM().size(); i++) {
/* 177 */         ParamDTO parmdto = root
/* 178 */           .getREQUEST().getPARAM().get(i);
/* 179 */         if (parmdto.getNAME().equals("ORIGINALNOTICENO")) {
/* 180 */           Originalnoticeno = parmdto.getVALUE();
/*     */         }
/*     */       } 
/*     */       
/* 184 */       HBSession session = HBUtil.getHBSession();
/*     */       
/*     */       try {
/* 187 */         CallableStatement proc = session.connection().prepareCall(
/* 188 */             "{ call sbp_czjf_interface_sty_jx.p_tuifei(?) }");
/* 189 */         proc.setString(1, Originalnoticeno);
/* 190 */         proc.execute();
/*     */         
/* 192 */         if (proc != null) {
/* 193 */           proc.close();
/*     */         }
/* 195 */       } catch (SQLException e) {
/* 196 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */     
/* 200 */     return feishuisenddto;
/*     */   }
/*     */   
/*     */   public FeishuiDanweiDTO getFeiShuiDanwei() throws Exception {
/* 204 */     String CHANNELNO = "330401003";
/* 205 */     FeishuiDanweiDTO feishuidanweidto = new FeishuiDanweiDTO();
/* 206 */     String sendxml = "";
/* 207 */     sendxml = String.valueOf(sendxml) + "<?xml version=\"1.0\" encoding=\"utf-8\" ?>";
/* 208 */     sendxml = String.valueOf(sendxml) + "<ROOT>";
/* 209 */     sendxml = String.valueOf(sendxml) + "\t<REQUEST>";
/* 210 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"CHANNELNO\">" + CHANNELNO + "</PARAM>";
/* 211 */     sendxml = String.valueOf(sendxml) + "\t\t<PARAM NAME=\"CHECKCODE\"></PARAM>";
/* 212 */     sendxml = String.valueOf(sendxml) + "     </REQUEST>";
/* 213 */     sendxml = String.valueOf(sendxml) + "\t<RESPONSE/>";
/* 214 */     sendxml = String.valueOf(sendxml) + "</ROOT>";
/*     */     
/* 216 */     CZCollectionTradeService tradeservice = new CZCollectionTradeService();
/* 217 */     String receiveinfo = tradeservice.Get_Basic_Info(sendxml);
/*     */     
/* 219 */     RootResponseDTO root = 
/* 220 */       (RootResponseDTO)JXUtil.jxInParse(
/* 221 */         "application/xml", 
/* 222 */         receiveinfo, 
/* 223 */         RootResponseDTO.class);
/* 224 */     if (root.getIS_SUCCESS().getCODE().equals("00")) {
/* 225 */       int i = 0; for (; i < 
/* 226 */         root.getRESPONSE().getRESULT().getDETAIL().size(); i++) {
/* 227 */         DetailDTO detaildto = root.getRESPONSE().getRESULT()
/* 228 */           .getDETAIL().get(i);
/* 229 */         if (detaildto != null && !detaildto.equals("") && 
/* 230 */           detaildto.getCHANNELNO() != null && 
/* 231 */           !detaildto.getCHANNELNO().equals("")) {
/* 232 */           feishuidanweidto.setCHANNELNO(detaildto.getCHANNELNO());
/* 233 */           feishuidanweidto.setCHANNELNAME(detaildto.getCHANNELNAME());
/* 234 */           feishuidanweidto.setENTECODE(detaildto.getENTECODE());
/* 235 */           feishuidanweidto.setENTENAME(detaildto.getENTENAME());
/* 236 */           feishuidanweidto.setREGICODE(detaildto.getREGICODE());
/* 237 */           feishuidanweidto.setREGINAME(detaildto.getENTENAME());
/* 238 */           List<FeiShuiZhishouDTO> feishuizhishoudtolist = new ArrayList<FeiShuiZhishouDTO>();
/*     */           
/* 240 */           for (int j = 0; j < detaildto.getPROJECT().size(); j++) {
/* 241 */             ProjectDTO projectdto = detaildto.getPROJECT().get(j);
/* 242 */             if (projectdto != null && !projectdto.equals("") && 
/* 243 */               projectdto.getCHITCODE() != null && 
/* 244 */               !projectdto.getCHITCODE().equals("")) {
/*     */               
/* 246 */               FeiShuiZhishouDTO feishuizhishoudto = new FeiShuiZhishouDTO();
/* 247 */               feishuizhishoudto.setCHITCODE(
/* 248 */                   projectdto.getCHITCODE());
/* 249 */               feishuizhishoudto.setCHITNAME(
/* 250 */                   projectdto.getCHITNAME());
/* 251 */               feishuizhishoudto.setINITCODE(
/* 252 */                   projectdto.getINITCODE());
/* 253 */               feishuizhishoudto.setINITNAME(
/* 254 */                   projectdto.getINITNAME());
/* 255 */               feishuizhishoudto.setSECTIONCODE(
/* 256 */                   projectdto.getSECTIONCODE());
/* 257 */               feishuizhishoudto.setSECTIONNAME(
/* 258 */                   projectdto.getSECTIONNAME());
/* 259 */               feishuizhishoudto.setSTANDARDTYPE(
/* 260 */                   projectdto.getSTANDARDTYPE());
/* 261 */               feishuizhishoudto.setFIXSTANDARD(
/* 262 */                   projectdto.getFIXSTANDARD());
/* 263 */               feishuizhishoudto.setMAXSTANDARD(
/* 264 */                   projectdto.getMAXSTANDARD());
/* 265 */               feishuizhishoudto.setMINSTANDARD(
/* 266 */                   projectdto.getMINSTANDARD());
/* 267 */               feishuizhishoudtolist.add(feishuizhishoudto);
/*     */             } 
/*     */           } 
/*     */ 
/*     */           
/* 272 */           feishuidanweidto
/* 273 */             .setFeishuizhishoudto(feishuizhishoudtolist);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 277 */       System.out.println(root.getERRMSG());
/*     */     } 
/* 279 */     return feishuidanweidto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void getFeiShuidowning(String aae002a, String aae002b) throws Exception {
/* 284 */     FTPUtil ftp = new FTPUtil();
/* 285 */     String tradeid = CZCollectionTradeLogBS.getTradeID();
/* 286 */     ftp.doReceiveFtpFiles(tradeid, aae002a, aae002b, "", "");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void gettest1() throws Exception {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DuiZhangDTO getDuiZhangdowning(String aae002a, String aae002b) throws Exception {
/* 305 */     HBSession session = HBUtil.getHBSession();
/* 306 */     DuiZhangDTO duizhangdto = new DuiZhangDTO();
/* 307 */     SQLQuery query = session.createSQLQuery("select count(distinct certificateno) certificateno_ty ,nvl(sum(paymoney),0) paymoney_ty, nvl(sum(case when paymoney > 0 then paymoney else 0 end),0) paymoneyz_ty,nvl(sum(case when paymoney < 0 then paymoney else 0 end),0) paymoneyf_ty  from Czdz01 a, Czdz02 b where a.transid = b.transid and a.tradedate between '" + 
/*     */         
/* 309 */         aae002a + "' and '" + aae002b + "' ");
/* 310 */     Iterator<Object[]> ite = query.list().iterator();
/* 311 */     while (ite.hasNext()) {
/* 312 */       Object[] obj = ite.next();
/* 313 */       duizhangdto.setCertificateno_ty(obj[0].toString());
/* 314 */       duizhangdto.setPaymoney_ty(obj[1].toString());
/* 315 */       duizhangdto.setPaymoneyz_ty(obj[2].toString());
/* 316 */       duizhangdto.setPaymoneyf_ty(obj[3].toString());
/*     */     } 
/*     */     
/* 319 */     SQLQuery query1 = session.createSQLQuery(" select count(distinct certificateno) certificateno_bd,nvl(sum(paymoney),0) paymoney_bd, nvl(sum(case when paymoney > 0 then paymoney else 0 end),0) paymoneyz_bd, nvl(sum(case when paymoney < 0 then paymoney else 0 end),0) paymoneyf_bd  from Cz23 where makedate  between '" + 
/*     */         
/* 321 */         aae002a + "' and '" + aae002b + "' ");
/*     */     
/* 323 */     Iterator<Object[]> ite1 = query1.list().iterator();
/* 324 */     while (ite1.hasNext()) {
/* 325 */       Object[] obj1 = ite1.next();
/* 326 */       duizhangdto.setCertificateno_bd(obj1[0].toString());
/* 327 */       duizhangdto.setPaymoney_bd(obj1[1].toString());
/* 328 */       duizhangdto.setPaymoneyz_bd(obj1[2].toString());
/* 329 */       duizhangdto.setPaymoneyf_bd(obj1[3].toString());
/*     */     } 
/*     */     
/* 332 */     return duizhangdto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\feishuijk\FeiShuiResultVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
