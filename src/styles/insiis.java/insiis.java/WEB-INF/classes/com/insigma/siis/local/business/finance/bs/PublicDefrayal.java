/*      */ package WEB.com.insigma.siis.local.business.finance.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac11;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*      */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*      */ import com.insigma.siis.local.business.finance.bs.Ad52DTO;
/*      */ import com.insigma.siis.local.business.finance.bs.Defrayal;
/*      */ import com.insigma.siis.local.business.finance.bs.DisposablePaymentDetailDTO;
/*      */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad15;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad52;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad80;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad80Id;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad82;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad82Id;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad83;
/*      */ import com.insigma.siis.local.business.finance.entity.Ad83Id;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.math.BigDecimal;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class PublicDefrayal
/*      */   extends Defrayal
/*      */ {
/*      */   private Long sno;
/*      */   private String aaa121s;
/*      */   
/*      */   public String getAaa121s() {
/*   52 */     return this.aaa121s;
/*      */   }
/*      */   
/*      */   public void setAaa121s(String aaa121s) {
/*   56 */     this.aaa121s = aaa121s;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void myAudit(Long aaz308) throws AppException {
/*   65 */     setAaz308(aaz308);
/*   66 */     super.audit();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void auditmy() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void audit() throws AppException {
/*   78 */     BusinessLogBS.eventAudit(this.sno, (IEventAudit)new Object(this));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long saves(Long aae002s) throws AppException {
/*  124 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*  126 */     String hql = "select t.ca,t.ca1,t.ca2,t.ca3,t.ca4,t.ca5,t.ca6,t.ca7,t.ca8,t.ca9,t.ca14,t.ca16,t.ca17,t.ead028,t.ca19,t.ca20,t.ca21,t.ca22,t.ca23 from Ad81 t where t.aae002=" + aae002s + " ";
/*  127 */     SQLQuery sQLQuery1 = session.createSQLQuery(hql);
/*  128 */     List<?> list = sQLQuery1.list();
/*  129 */     String acdd = "";
/*  130 */     Long ead028 = Long.valueOf(HBUtil.getSequence("SQ_EAD028"));
/*  131 */     Double ead136 = Double.valueOf(0.0D);
/*  132 */     for (int i = 0; i < list.size(); i++) {
/*  133 */       for (int j = 0; j < 14; j++) {
/*      */         
/*  135 */         Ad15 dto = new Ad15();
/*  136 */         dto.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/*  137 */         dto.setEad028(ead028);
/*  138 */         String aac = (String)((Object[])list.get(i))[0];
/*  139 */         if (aac.equals("01")) {
/*  140 */           acdd = "浼佷笟閫€浼?;
/*      */           
/*  142 */           if (j == 0) {
/*  143 */             ead136 = Double.valueOf(Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()).doubleValue());
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  148 */             ad15save("浼佷笟鍏昏€?, "1003", ead136, "", ead028);
/*  149 */             ad15save("鍐涜浆琛ュ姪", "11010701", Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()), "", ead028);
/*  150 */             ad15save("鍥戒紒鑱屾暀骞兼暀", "11010702", Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()), "", ead028);
/*  151 */             ad15save("绀惧尯缁煎悎琛ヨ创", "1003", Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()), "", ead028);
/*  152 */             ad15save("鍐涜浆骞查儴甯傜骇琛ヨ创", "11010707", Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()), "", ead028);
/*  153 */             ad15save("鏀胯皟浼佸競绾цˉ璐?, "11010707", Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()), "", ead028);
/*      */           }
/*      */         
/*  156 */         } else if (aac.equals("02")) {
/*  157 */           acdd = "鑷皨鑱屼笟閫€浼?;
/*      */           
/*  159 */           if (j == 1) {
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  164 */             ad15save("浼佷笟鍏昏€?, "1003", Double.valueOf(Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()).doubleValue()), "", ead028);
/*  165 */             ad15save("鍐涜浆琛ュ姪", "11010701", Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()), "", ead028);
/*  166 */             ad15save("鍥戒紒鑱屾暀骞兼暀", "11010702", Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()), "", ead028);
/*  167 */             ad15save("绀惧尯缁煎悎琛ヨ创", "1003", Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()), "", ead028);
/*  168 */             ad15save("鍐涜浆骞查儴甯傜骇琛ヨ创", "11010707", Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()), "", ead028);
/*  169 */             ad15save("鏀胯皟浼佸競绾цˉ璐?, "11010707", Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()), "", ead028);
/*      */           } 
/*  171 */         } else if (aac.equals("03")) {
/*  172 */           acdd = "浼佷笟閫€鑱?;
/*      */           
/*  174 */           if (j == 2) {
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  179 */             ad15save("浼佷笟鍏昏€?, "1003", Double.valueOf(Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()).doubleValue()), "", ead028);
/*  180 */             ad15save("鍐涜浆琛ュ姪", "11010701", Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()), "", ead028);
/*  181 */             ad15save("鍥戒紒鑱屾暀骞兼暀", "11010702", Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()), "", ead028);
/*  182 */             ad15save("绀惧尯缁煎悎琛ヨ创", "1003", Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()), "", ead028);
/*  183 */             ad15save("鍐涜浆骞查儴甯傜骇琛ヨ创", "11010707", Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()), "", ead028);
/*  184 */             ad15save("鏀胯皟浼佸競绾цˉ璐?, "11010707", Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()), "", ead028);
/*      */           } 
/*  186 */         } else if (aac.equals("04")) {
/*  187 */           acdd = "鑷皨鑱屼笟閫€鑱?;
/*      */           
/*  189 */           if (j == 3) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  195 */             ad15save("浼佷笟鍏昏€?, "1003", Double.valueOf(Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()).doubleValue()), "", ead028);
/*  196 */             ad15save("鍐涜浆琛ュ姪", "11010701", Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()), "", ead028);
/*  197 */             ad15save("绀惧尯缁煎悎琛ヨ创", "1003", Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()), "", ead028);
/*  198 */             ad15save("鍥戒紒鑱屾暀骞兼暀", "11010702", Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()), "", ead028);
/*  199 */             ad15save("鍐涜浆骞查儴甯傜骇琛ヨ创", "11010707", Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()), "", ead028);
/*  200 */             ad15save("鏀胯皟浼佸競绾цˉ璐?, "11010707", Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()), "", ead028);
/*      */           } 
/*  202 */         } else if (aac.equals("05")) {
/*  203 */           acdd = "绂讳紤浜哄憳";
/*      */           
/*  205 */           if (j == 4) {
/*      */ 
/*      */             
/*  208 */             ad15save("浼佷笟鍏昏€?, "1003", Double.valueOf(((BigDecimal)((Object[])list.get(i))[7]).doubleValue()), "", ead028);
/*  209 */             ad15save("绂讳紤浜岃垂", "11010705", Double.valueOf(((BigDecimal)((Object[])list.get(i))[10]).doubleValue()), "", ead028);
/*      */           } 
/*  211 */         } else if (aac.equals("06")) {
/*  212 */           acdd = "鍦熷緛浜哄憳";
/*      */           
/*  214 */           if (j == 5)
/*      */           {
/*  216 */             ad15save("鍦熷緛", "1003", Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()), "", ead028);
/*      */           }
/*  218 */         } else if (aac.equals("07")) {
/*  219 */           acdd = "鍐滃鐭ユ儏";
/*      */           
/*  221 */           if (j == 6)
/*      */           {
/*  223 */             ad15save("鍐滃", "1003", Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()), "", ead028);
/*      */           }
/*      */         } 
/*      */         
/*  227 */         if (j == 0 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[2]).doubleValue()).doubleValue() != 0.0D) {
/*  228 */           dto.setEad142(String.valueOf(acdd) + "鍩虹鍏昏€侀噾");
/*      */           
/*  230 */           dto.setEad004("50010101");
/*  231 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[2]).doubleValue()));
/*  232 */         } else if (j == 1 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()).doubleValue() != 0.0D) {
/*  233 */           dto.setEad142(String.valueOf(acdd) + "涓汉璐︽埛鍏昏€侀噾");
/*      */           
/*  235 */           dto.setEad004("5001010201");
/*  236 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()));
/*  237 */         } else if (j == 2 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()).doubleValue() != 0.0D) {
/*  238 */           dto.setEad142(String.valueOf(acdd) + "杩囨浮閲戝拰璋冭妭閲?);
/*      */           
/*  240 */           dto.setEad004("50010103");
/*  241 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()));
/*  242 */         } else if (j == 3 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[7]).doubleValue()).doubleValue() != 0.0D) {
/*  243 */           dto.setEad142(String.valueOf(acdd) + "绂讳紤閲?);
/*      */           
/*  245 */           dto.setEad004("50010104");
/*  246 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[7]).doubleValue()));
/*  247 */         } else if (j == 4 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[8]).doubleValue()).doubleValue() != 0.0D) {
/*  248 */           dto.setEad142(String.valueOf(acdd) + "閫€浼戦噾");
/*      */           
/*  250 */           dto.setEad004("50010105");
/*  251 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[8]).doubleValue()));
/*  252 */         } else if (j == 5 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[9]).doubleValue()).doubleValue() != 0.0D) {
/*  253 */           dto.setEad142(String.valueOf(acdd) + "閫€鑱岄噾");
/*      */           
/*  255 */           dto.setEad004("50010106");
/*  256 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[9]).doubleValue()));
/*  257 */         } else if (j == 6 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[10]).doubleValue()).doubleValue() != 0.0D) {
/*  258 */           dto.setEad142(String.valueOf(acdd) + "绂讳紤浜岃垂");
/*      */           
/*  260 */           dto.setEad004("11010705");
/*  261 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[10]).doubleValue()));
/*  262 */         } else if (j == 7 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()).doubleValue() != 0.0D) {
/*  263 */           dto.setEad142(String.valueOf(acdd) + "鍐涜浆骞查儴琛ュ姪");
/*      */           
/*  265 */           dto.setEad004("11010701");
/*  266 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[11]).doubleValue()));
/*      */         }
/*  268 */         else if (j == 8 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[12]).doubleValue()).doubleValue() != 0.0D) {
/*  269 */           dto.setEad142(String.valueOf(acdd) + "鑱屽伐寮傚湴灏忕梾鍖呭共璐?);
/*      */           
/*  271 */           dto.setEad004("50102");
/*  272 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[12]).doubleValue()));
/*  273 */         } else if (j == 9 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[14]).doubleValue()).doubleValue() != 0.0D) {
/*  274 */           dto.setEad142(String.valueOf(acdd) + "鍩烘湰鍏昏€侀噾琛ヨ创");
/*      */           
/*  276 */           dto.setEad004("50010101");
/*  277 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[14]).doubleValue()));
/*  278 */         } else if (j == 10 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()).doubleValue() != 0.0D) {
/*  279 */           dto.setEad142(String.valueOf(acdd) + "鍩虹鍏昏€侀噾");
/*      */           
/*  281 */           dto.setEad004("50010101");
/*  282 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[15]).doubleValue()));
/*      */         }
/*  284 */         else if (j == 11 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()).doubleValue() != 0.0D) {
/*  285 */           dto.setEad142(String.valueOf(acdd) + "鍥戒紒鑱屾暀骞兼暀");
/*      */           
/*  287 */           dto.setEad004("11010702");
/*  288 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[16]).doubleValue()));
/*      */         }
/*  290 */         else if (j == 12 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()).doubleValue() != 0.0D) {
/*  291 */           dto.setEad142(String.valueOf(acdd) + "鍐涜浆骞查儴瀹為檯琛ヨ创");
/*      */           
/*  293 */           dto.setEad004("11010707");
/*  294 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[17]).doubleValue()));
/*      */         }
/*  296 */         else if (j == 13 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()).doubleValue() != 0.0D) {
/*  297 */           dto.setEad142(String.valueOf(acdd) + "鏀胯皟浼佸疄闄呰ˉ璐?);
/*      */           
/*  299 */           dto.setEad004("11010707");
/*  300 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[18]).doubleValue()));
/*      */         } else {
/*      */           continue;
/*      */         } 
/*      */ 
/*      */         
/*  306 */         dto.setEad144(Double.valueOf(0.0D));
/*  307 */         dto.setEad146("");
/*  308 */         dto.setEad147("");
/*  309 */         dto.setEad148("");
/*  310 */         dto.setEad149("0");
/*  311 */         session.save(dto);
/*      */         continue;
/*      */       } 
/*      */     } 
/*  315 */     String sql = "select sum(t.ca1),t.ead028,sum(t.ca12) from Ad81 t where t.aae002=" + aae002s + " group by ead028";
/*  316 */     SQLQuery sQLQuery2 = session.createSQLQuery(sql);
/*  317 */     List<?> list1 = sQLQuery2.list();
/*  318 */     if (list1.size() > 0) {
/*  319 */       Ad13 dto = new Ad13();
/*  320 */       CopyIgnoreProperty.copy(list1.get(0), dto);
/*  321 */       dto.setEad030(new Long("0"));
/*  322 */       dto.setAaa121("I99998");
/*  323 */       dto.setEad040("108");
/*  324 */       dto.setEad130("1");
/*  325 */       dto.setEad028(ead028);
/*  326 */       dto.setEad041(Double.valueOf(Double.valueOf(((BigDecimal)((Object[])list1.get(0))[0]).doubleValue()).doubleValue() - Double.valueOf(((BigDecimal)((Object[])list1.get(0))[2]).doubleValue()).doubleValue()));
/*  327 */       dto.setEad014(new Long("1006"));
/*  328 */       dto.setEad005("700");
/*  329 */       dto.setAae013("浼佷笟鍏昏€佺ぞ浼氬寲鍙戞斁");
/*  330 */       String time = DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd");
/*  331 */       String datatime = time.substring(0, 10);
/*  332 */       dto.setEad131(DateUtil.stringToDate(datatime, "yyyy-MM-dd"));
/*  333 */       dto.setAae036(HBUtil.getSysdate());
/*  334 */       dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  335 */       session.save(dto);
/*      */     } 
/*      */ 
/*      */     
/*  339 */     String hqls = "select t.ac,t.ac11,t.aae002,t.aae117 from ad80 t where t.aae002='" + aae002s + "' ";
/*  340 */     SQLQuery sQLQuery3 = session.createSQLQuery(hqls);
/*  341 */     List<?> lists = sQLQuery3.list();
/*  342 */     for (int k = 0; k < lists.size(); k++) {
/*  343 */       Ad80Id adid = new Ad80Id();
/*  344 */       Ad80 ad80 = new Ad80();
/*      */       
/*  346 */       adid.setAae002(Long.valueOf(((BigDecimal)((Object[])lists.get(k))[2]).longValue()));
/*  347 */       adid.setAc((String)((Object[])lists.get(k))[0]);
/*  348 */       ad80.setAc11(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[1]).doubleValue()));
/*  349 */       ad80.setId(adid);
/*  350 */       ad80.setAae117("9");
/*  351 */       session.update(ad80);
/*      */     } 
/*      */ 
/*      */     
/*  355 */     this.sno = BusinessLogBS.initializeBusLog("I99998", "1");
/*  356 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  357 */     eventDto.setAaz002(this.sno);
/*  358 */     eventDto.setAaz309("AD81");
/*      */     try {
/*  360 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  361 */     } catch (Exception e) {
/*  362 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*      */     } 
/*  364 */     return this.sno;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void ad15save(String ead142, String ead004, Double ead144, String ead145, Long ead028) throws NumberFormatException, AppException {
/*  370 */     HBSession session = HBUtil.getHBSession();
/*  371 */     Ad15 ad151 = new Ad15();
/*  372 */     ad151.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/*      */     
/*  374 */     ad151.setEad142(ead142);
/*  375 */     ad151.setEad004(ead004);
/*  376 */     ad151.setEad143(Double.valueOf(0.0D));
/*  377 */     ad151.setEad144(ead144);
/*  378 */     ad151.setEad145(ead145);
/*  379 */     ad151.setEad146("");
/*  380 */     ad151.setEad147("");
/*  381 */     ad151.setEad148("");
/*  382 */     ad151.setEad149("0");
/*  383 */     ad151.setEad028(ead028);
/*  384 */     session.save(ad151);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long saveAd82(Long aae002s) throws AppException {
/*  392 */     Long ead028 = Long.valueOf(HBUtil.getSequence("SQ_EAD028"));
/*  393 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*  395 */     String hql = "select t.aae002,sum(t.ac02),sum(t.ac03),sum(t.ac04),sum(t.ac05),sum(t.ac01),sum(t.ac06),sum(t.ac07),sum(t.ac08),sum(t.ac09),sum(t.ac10) from ad82 t where t.aae002=" + aae002s + " group by t.aae002";
/*  396 */     SQLQuery sQLQuery1 = session.createSQLQuery(hql);
/*  397 */     List<?> list = sQLQuery1.list();
/*  398 */     for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  431 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()).doubleValue() != 0.0D) {
/*  432 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀剧浼戣垂", "50010104", Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()), new Double(0.0D), "", ead028);
/*  433 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀?, "1003", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()), "", ead028);
/*      */       } 
/*  435 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[2]).doubleValue()).doubleValue() != 0.0D) {
/*  436 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀剧浼戜簩璐?, "11010705", Double.valueOf(((BigDecimal)((Object[])list.get(i))[2]).doubleValue()), new Double(0.0D), "", ead028);
/*  437 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀剧浼戜簩璐?, "11010705", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[2]).doubleValue()), "", ead028);
/*      */       } 
/*  439 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()).doubleValue() != 0.0D) {
/*  440 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀鹃€€浼戦噾棰?, "50010105", Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()), new Double(0.0D), "", ead028);
/*  441 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀?, "1003", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()), "", ead028);
/*      */       } 
/*  443 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()).doubleValue() != 0.0D) {
/*  444 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀鹃€€鑱岄噾棰?, "5020107", Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()), new Double(0.0D), "", ead028);
/*  445 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀?, "1003", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()), "", ead028);
/*      */       } 
/*  447 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[6]).doubleValue()).doubleValue() != 0.0D) {
/*  448 */         ad15savead82("浜嬩笟涓汉鍏昏€侀噾琛ヨ创锛堥€€浼戯級", "50010107", Double.valueOf(((BigDecimal)((Object[])list.get(i))[6]).doubleValue()), new Double(0.0D), "", ead028);
/*  449 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀?, "1003", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[6]).doubleValue()), "", ead028);
/*      */       } 
/*  451 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[7]).doubleValue()).doubleValue() != 0.0D) {
/*  452 */         ad15savead82("浜嬩笟涓汉绀惧尯缁煎悎琛ヨ创锛堥€€浼戯級", "50010107", Double.valueOf(((BigDecimal)((Object[])list.get(i))[7]).doubleValue()), new Double(0.0D), "", ead028);
/*  453 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀?, "1003", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[7]).doubleValue()), "", ead028);
/*      */       } 
/*  455 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[8]).doubleValue()).doubleValue() != 0.0D) {
/*  456 */         ad15savead82("浜嬩笟涓汉鍏昏€侀噾琛ヨ创锛堥€€鑱岋級", "5020107", Double.valueOf(((BigDecimal)((Object[])list.get(i))[8]).doubleValue()), new Double(0.0D), "", ead028);
/*  457 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀?, "1003", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[8]).doubleValue()), "", ead028);
/*      */       } 
/*  459 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[9]).doubleValue()).doubleValue() != 0.0D) {
/*  460 */         ad15savead82("浜嬩笟涓汉绀惧尯缁煎悎琛ヨ创锛堥€€鑱岋級", "5020108", Double.valueOf(((BigDecimal)((Object[])list.get(i))[9]).doubleValue()), new Double(0.0D), "", ead028);
/*  461 */         ad15savead82("浜嬩笟绀句細鍖栧彂鏀?, "1003", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[9]).doubleValue()), "", ead028);
/*      */       } 
/*  463 */       if (Double.valueOf(((BigDecimal)((Object[])list.get(i))[10]).doubleValue()).doubleValue() != 0.0D) {
/*  464 */         ad15savead82("浜嬩笟涓汉鍐涜浆甯傜骇琛ヨ创", "11010701", Double.valueOf(((BigDecimal)((Object[])list.get(i))[10]).doubleValue()), new Double(0.0D), "", ead028);
/*  465 */         ad15savead82("浜嬩笟涓汉鍐涜浆甯傜骇琛ヨ创", "11010701", new Double(0.0D), Double.valueOf(((BigDecimal)((Object[])list.get(i))[10]).doubleValue()), "", ead028);
/*      */       } 
/*  467 */       Ad13 dto = new Ad13();
/*  468 */       CopyIgnoreProperty.copy(list.get(i), dto);
/*  469 */       dto.setEad030(new Long("0"));
/*  470 */       dto.setAaa121("I99999");
/*  471 */       dto.setEad040("108");
/*  472 */       dto.setEad130("1");
/*  473 */       dto.setEad028(ead028);
/*  474 */       dto.setEad041(Double.valueOf(((BigDecimal)((Object[])list.get(i))[5]).doubleValue()));
/*      */ 
/*      */       
/*  477 */       dto.setEad014(new Long("861"));
/*  478 */       dto.setEad005("705");
/*  479 */       dto.setAae013("浜嬩笟鍏昏€佺ぞ浼氬寲鍙戞斁");
/*  480 */       String time = DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd");
/*  481 */       String datatime = time.substring(0, 10);
/*  482 */       dto.setEad131(DateUtil.stringToDate(datatime, "yyyy-MM-dd"));
/*  483 */       dto.setAae036(HBUtil.getSysdate());
/*  484 */       dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  485 */       session.save(dto);
/*      */     } 
/*      */ 
/*      */     
/*  489 */     String hqls = "select t.ac,t.ac01,t.ac02,t.ac03,t.ac04,t.ac05,t.aae002,t.aae117 from ad82 t where t.aae002='" + aae002s + "' ";
/*  490 */     SQLQuery sQLQuery2 = session.createSQLQuery(hqls);
/*  491 */     List<?> lists = sQLQuery2.list();
/*  492 */     for (int k = 0; k < lists.size(); k++) {
/*  493 */       Ad82Id adid = new Ad82Id();
/*  494 */       Ad82 ad82 = new Ad82();
/*      */       
/*  496 */       adid.setAae002(Long.valueOf(((BigDecimal)((Object[])lists.get(k))[6]).longValue()));
/*  497 */       adid.setAc((String)((Object[])lists.get(k))[0]);
/*  498 */       ad82.setAc01(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[1]).doubleValue()));
/*  499 */       ad82.setAc02(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[2]).doubleValue()));
/*  500 */       ad82.setAc03(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[3]).doubleValue()));
/*  501 */       ad82.setAc04(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[4]).doubleValue()));
/*  502 */       ad82.setAc05(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[5]).doubleValue()));
/*  503 */       ad82.setId(adid);
/*  504 */       ad82.setAae117("9");
/*  505 */       session.update(ad82);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  516 */     this.sno = BusinessLogBS.initializeBusLog("I99999", "1");
/*  517 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  518 */     eventDto.setAaz002(this.sno);
/*  519 */     eventDto.setAaz309("AD82");
/*      */     try {
/*  521 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  522 */     } catch (Exception e) {
/*  523 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*      */     } 
/*  525 */     return this.sno;
/*      */   }
/*      */   public void ad15savead82(String ead142, String ead004, Double ead143, Double ead144, String ead145, Long ead028) throws NumberFormatException, AppException {
/*  528 */     HBSession session = HBUtil.getHBSession();
/*  529 */     Ad15 ad151 = new Ad15();
/*  530 */     ad151.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/*      */     
/*  532 */     ad151.setEad142(ead142);
/*  533 */     ad151.setEad004(ead004);
/*  534 */     ad151.setEad143(ead143);
/*  535 */     ad151.setEad144(ead144);
/*  536 */     ad151.setEad145(ead145);
/*  537 */     ad151.setEad146("");
/*  538 */     ad151.setEad147("");
/*  539 */     ad151.setEad148("");
/*  540 */     ad151.setEad149("0");
/*  541 */     ad151.setEad028(ead028);
/*  542 */     session.save(ad151);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long saveAd83(Long aae002s) throws AppException {
/*  549 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*  551 */     String hql = "select t.aac013,t.ca2,t.ca3,t.ca4,t.ca5,t.ca6,t.ca7,t.ca8,t.ca9 from Ad83 t where t.aae002=" + aae002s + " ";
/*  552 */     SQLQuery sQLQuery1 = session.createSQLQuery(hql);
/*  553 */     List<?> list = sQLQuery1.list();
/*  554 */     String acdd = "";
/*  555 */     Long ead028 = Long.valueOf(HBUtil.getSequence("SQ_EAD028"));
/*  556 */     Double ead136 = Double.valueOf(0.0D);
/*  557 */     for (int i = 0; i < list.size(); i++) {
/*  558 */       for (int j = 0; j <= 6; j++) {
/*      */         
/*  560 */         Ad15 dto = new Ad15();
/*  561 */         dto.setEad141(Long.valueOf(HBUtil.getSequence("SQ_EAD141")));
/*  562 */         dto.setEad028(ead028);
/*  563 */         String aac = (String)((Object[])list.get(i))[0];
/*  564 */         if (aac.equals("3")) {
/*  565 */           acdd = "鏈夊湴灞呮皯";
/*  566 */           dto.setEad145("01");
/*  567 */         } else if (aac.equals("2")) {
/*  568 */           acdd = "鏃犲湴灞呮皯";
/*  569 */           dto.setEad145("02");
/*      */         } 
/*      */         
/*  572 */         if (j == 0 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()).doubleValue() != 0.0D) {
/*  573 */           dto.setEad142(String.valueOf(acdd) + "鍩虹鍏昏€侀噾鏀嚭");
/*  574 */           dto.setEad004("5010101");
/*  575 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[1]).doubleValue()));
/*  576 */         } else if (j == 1 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[2]).doubleValue()).doubleValue() != 0.0D) {
/*  577 */           dto.setEad142(String.valueOf(acdd) + "缂磋垂骞撮檺鍏昏€侀噾鏀嚭");
/*  578 */           dto.setEad004("50102");
/*  579 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[2]).doubleValue()));
/*  580 */         } else if (j == 2 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()).doubleValue() != 0.0D) {
/*  581 */           dto.setEad142(String.valueOf(acdd) + "浼樺緟鍏昏€侀噾鏀嚭");
/*  582 */           dto.setEad004("50104");
/*  583 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[3]).doubleValue()));
/*  584 */         } else if (j == 3 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()).doubleValue() != 0.0D) {
/*  585 */           dto.setEad142(String.valueOf(acdd) + "鏀跨瓥鎬ц皟澧?);
/*  586 */           dto.setEad004("5010102");
/*  587 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[4]).doubleValue()));
/*  588 */         } else if (j == 4 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[5]).doubleValue()).doubleValue() != 0.0D) {
/*  589 */           dto.setEad142(String.valueOf(acdd) + "涓汉缂磋垂甯愭埛鏀嚭");
/*  590 */           dto.setEad004("5020101");
/*  591 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[5]).doubleValue()));
/*  592 */         } else if (j == 5 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[6]).doubleValue()).doubleValue() != 0.0D) {
/*  593 */           dto.setEad142(String.valueOf(acdd) + "姝ｅ父琛ヨ创鏀嚭");
/*  594 */           dto.setEad004("502010201");
/*  595 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[6]).doubleValue()));
/*  596 */         } else if (j == 6 && Double.valueOf(((BigDecimal)((Object[])list.get(i))[7]).doubleValue()).doubleValue() != 0.0D) {
/*  597 */           dto.setEad142(String.valueOf(acdd) + "璁＄敓琛ヨ创鏀嚭");
/*  598 */           dto.setEad004("502010202");
/*  599 */           dto.setEad143(Double.valueOf(((BigDecimal)((Object[])list.get(i))[7]).doubleValue()));
/*      */         } else {
/*      */           continue;
/*      */         } 
/*      */         
/*  604 */         dto.setEad144(Double.valueOf(0.0D));
/*  605 */         dto.setEad146("");
/*  606 */         dto.setEad147("");
/*  607 */         dto.setEad148("");
/*  608 */         dto.setEad149("0");
/*  609 */         session.save(dto);
/*      */         continue;
/*      */       } 
/*      */     } 
/*  613 */     String sql = "select sum(t.ca9) from Ad83 t where t.aae002=" + aae002s;
/*  614 */     SQLQuery sQLQuery2 = session.createSQLQuery(sql);
/*  615 */     List<?> list1 = sQLQuery2.list();
/*  616 */     if (list1.size() > 0) {
/*  617 */       Ad13 dto = new Ad13();
/*  618 */       CopyIgnoreProperty.copy(list1.get(0), dto);
/*  619 */       dto.setEad030(new Long("0"));
/*  620 */       dto.setAaa121("T99998");
/*  621 */       dto.setEad040("108");
/*  622 */       dto.setEad130("1");
/*  623 */       dto.setEad028(ead028);
/*  624 */       BigDecimal a = (BigDecimal)list1.get(0);
/*  625 */       dto.setEad041(Double.valueOf(((BigDecimal)list1.get(0)).doubleValue()));
/*  626 */       dto.setEad014(new Long("3"));
/*  627 */       dto.setEad005("881");
/*  628 */       dto.setAae013("灞呬繚鍏昏€佺ぞ浼氬寲鍙戞斁");
/*  629 */       String time = DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd");
/*  630 */       String datatime = time.substring(0, 10);
/*  631 */       dto.setEad131(DateUtil.stringToDate(datatime, "yyyy-MM-dd"));
/*  632 */       dto.setAae036(HBUtil.getSysdate());
/*  633 */       dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  634 */       session.save(dto);
/*  635 */       ad15save("灞呬繚绀句細鍖栧彂鏀?, "104", Double.valueOf(((BigDecimal)list1.get(0)).doubleValue()), "", ead028);
/*      */     } 
/*      */ 
/*      */     
/*  639 */     String hqls = "select t.aae002,t.aac013,t.ca2,t.ca3,t.ca4,t.ca5,t.ca6,t.ca7,t.ca8,t.ca9,t.aae117 from ad83 t where t.aae002='" + aae002s + "' ";
/*  640 */     SQLQuery sQLQuery3 = session.createSQLQuery(hqls);
/*  641 */     List<?> lists = sQLQuery3.list();
/*  642 */     for (int k = 0; k < lists.size(); k++) {
/*  643 */       Ad83Id adid = new Ad83Id();
/*  644 */       Ad83 ad83 = new Ad83();
/*      */       
/*  646 */       adid.setAae002(Long.valueOf(((BigDecimal)((Object[])lists.get(k))[0]).longValue()));
/*  647 */       adid.setAac013((String)((Object[])lists.get(k))[1]);
/*  648 */       ad83.setCa2(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[2]).doubleValue()).doubleValue());
/*  649 */       ad83.setCa3(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[3]).doubleValue()).doubleValue());
/*  650 */       ad83.setCa4(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[4]).doubleValue()).doubleValue());
/*  651 */       ad83.setCa5(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[5]).doubleValue()).doubleValue());
/*  652 */       ad83.setCa6(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[6]).doubleValue()).doubleValue());
/*  653 */       ad83.setCa7(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[7]).doubleValue()).doubleValue());
/*  654 */       ad83.setCa8(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[8]).doubleValue()).doubleValue());
/*  655 */       ad83.setCa9(Double.valueOf(((BigDecimal)((Object[])lists.get(k))[9]).doubleValue()).doubleValue());
/*  656 */       ad83.setId(adid);
/*  657 */       ad83.setAae117("9");
/*  658 */       session.update(ad83);
/*      */     } 
/*      */ 
/*      */     
/*  662 */     this.sno = BusinessLogBS.initializeBusLog("T99998", "1");
/*  663 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  664 */     eventDto.setAaz002(this.sno);
/*  665 */     eventDto.setAaz309("AD83");
/*      */     try {
/*  667 */       Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  668 */     } catch (Exception e) {
/*  669 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*      */     } 
/*  671 */     return this.sno;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long save(Long bussId, Parameters p, List<Long> ead001_s) throws AppException {
/*  682 */     this.sno = bussId;
/*  683 */     List<Ad52DTO> listad52dto = getDefrayal(Parameters.access$0(p), Parameters.access$1(p), Parameters.access$2(p), Parameters.access$3(p), Parameters.access$4(p), Parameters.access$5(p), Parameters.access$6(p), Parameters.access$7(p), getFinanceanteDefray(ead001_s), Parameters.access$8(p), Parameters.access$9(p), Parameters.access$10(p));
/*  684 */     if (listad52dto != null && listad52dto.size() > 0) {
/*  685 */       for (Ad52DTO dto : listad52dto) {
/*  686 */         dto.setSno(this.sno);
/*  687 */         setAd52dto(dto);
/*  688 */         save();
/*      */       } 
/*      */     } else {
/*  691 */       throw new AppException("璐㈠姟鏀粯浜嬩欢涓虹┖!");
/*      */     } 
/*  693 */     return this.sno;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long save(String aaa121, Parameters p, List<Long> ead001_s) throws AppException {
/*  705 */     setAaa121s(aaa121);
/*  706 */     List<Ad52DTO> listad52dto = getDefrayal(Parameters.access$0(p), Parameters.access$1(p), Parameters.access$2(p), Parameters.access$3(p), Parameters.access$4(p), Parameters.access$5(p), Parameters.access$6(p), Parameters.access$7(p), getFinanceanteDefray(ead001_s), Parameters.access$8(p), Parameters.access$9(p), Parameters.access$10(p));
/*  707 */     if (listad52dto != null && listad52dto.size() > 0) {
/*  708 */       BusinessLogDTO logDto = new BusinessLogDTO();
/*  709 */       logDto.setAaa121(aaa121);
/*      */       
/*      */       try {
/*  712 */         this.sno = BusinessLogBS.initializeBusLog(aaa121, "1");
/*  713 */       } catch (Exception e) {
/*  714 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*      */       } 
/*  716 */       for (Ad52DTO dto : listad52dto) {
/*  717 */         dto.setSno(this.sno);
/*  718 */         setAd52dto(dto);
/*  719 */         save();
/*      */       } 
/*      */     } else {
/*  722 */       throw new AppException("璐㈠姟鏀粯浜嬩欢涓虹┖!");
/*      */     } 
/*  724 */     return this.sno;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  735 */     List<KeyAndValueDTO<Long, String>> list = null;
/*  736 */     String sql = null;
/*  737 */     aaa121 = aaa121.replaceAll("'", "'");
/*  738 */     sql = "select a.ead014,a.aae009||'('||a.AAE010||')' aae009 from ad03 a ,Ad04 b where a.ead014 = b.ead014 and Sbp_Public.f_Isbeingintersection('" + aaa121 + "',b.aaa121,',')=1 group by a.ead014,a.aae009||'('||a.AAE010||')'";
/*      */     
/*  740 */     HBSession session = HBUtil.getHBSession();
/*  741 */     CommonQueryBS query = new CommonQueryBS();
/*  742 */     query.setConnection(session.connection());
/*  743 */     query.setQuerySQL(sql);
/*  744 */     Vector<?> vector = query.query();
/*  745 */     Iterator<?> iterator = vector.iterator();
/*  746 */     if (iterator.hasNext()) {
/*  747 */       list = new LinkedList<KeyAndValueDTO<Long, String>>();
/*  748 */       while (iterator.hasNext()) {
/*  749 */         KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/*  750 */         HashMap tmp = (HashMap)iterator.next();
/*  751 */         if (tmp.get("ead014") != null)
/*  752 */           dto.setKey(Long.valueOf(tmp.get("ead014").toString())); 
/*  753 */         if (tmp.get("aae009") != null)
/*  754 */           dto.setValue(tmp.get("aae009").toString()); 
/*  755 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  758 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa100, String aaa102) throws AppException {
/*  770 */     List<KeyAndValueDTO<String, String>> list = null;
/*  771 */     aaa102 = aaa102.replaceAll("'", "'");
/*  772 */     HBSession session = HBUtil.getHBSession();
/*  773 */     CommonQueryBS query = new CommonQueryBS();
/*  774 */     query.setConnection(session.connection());
/*  775 */     String sql = "select a.aaa102,a.aaa103 from v_aa10 a where a.aaa100 ='" + aaa100 + "' and Sbp_Public.f_Isbeingintersection('" + aaa102 + "',a.aaa102,',')=1";
/*  776 */     query.setQuerySQL(sql);
/*  777 */     Vector<?> vector = query.query();
/*  778 */     Iterator<?> iterator = vector.iterator();
/*  779 */     if (iterator.hasNext()) {
/*  780 */       list = new LinkedList<KeyAndValueDTO<String, String>>();
/*  781 */       while (iterator.hasNext()) {
/*  782 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  783 */         HashMap tmp = (HashMap)iterator.next();
/*  784 */         dto.setKey(tmp.get("aaa102").toString());
/*  785 */         dto.setValue(tmp.get("aaa103").toString());
/*  786 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  789 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PerBankAccountDTO getPerBankAccountDTO(Long aac001, String aaa082) throws AppException {
/*  801 */     if (aac001 == null || aac001.longValue() == 0L) {
/*  802 */       throw new AppException("浜哄憳ID涓嶈兘涓虹┖");
/*      */     }
/*  804 */     HBSession session = HBUtil.getHBSession();
/*  805 */     Query query = session.createQuery("select a from Ac11 a where a.aac001 =:aac001 and a.aaa082 =:aaa082");
/*  806 */     query.setLong("aac001", aac001.longValue());
/*  807 */     query.setString("aaa082", aaa082);
/*  808 */     List<Ac11> list = query.list();
/*  809 */     PerBankAccountDTO dto = null;
/*  810 */     if (list != null && list.size() > 0) {
/*  811 */       dto = new PerBankAccountDTO();
/*  812 */       CopyIgnoreProperty.copy(list.get(0), dto);
/*      */     } 
/*  814 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121, String split) throws AppException {
/*  826 */     List<KeyAndValueDTO<String, String>> list = null;
/*  827 */     aaa121 = aaa121.replaceAll("'", "'");
/*  828 */     HBSession session = HBUtil.getHBSession();
/*  829 */     CommonQueryBS query = new CommonQueryBS();
/*  830 */     query.setConnection(session.connection());
/*  831 */     String sql = "select b.aaa102,b.aaa103 from Ad27 a,v_aa10 b where a.ead040 = b.aaa102 and b.aaa100 = 'EAD040'and Sbp_Public.f_Isbeingintersection(a.aaa121,'" + 
/*  832 */       aaa121 + "','" + split + "') = 1";
/*  833 */     query.setQuerySQL(sql);
/*  834 */     Vector<?> vector = query.query();
/*  835 */     Iterator<?> iterator = vector.iterator();
/*  836 */     if (iterator.hasNext()) {
/*  837 */       list = new LinkedList<KeyAndValueDTO<String, String>>();
/*  838 */       while (iterator.hasNext()) {
/*  839 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  840 */         HashMap tmp = (HashMap)iterator.next();
/*  841 */         dto.setKey(tmp.get("aaa102").toString());
/*  842 */         dto.setValue(tmp.get("aaa103").toString());
/*  843 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  846 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ad11DTO> getFinanceanteDefray(List<Long> ead001s) throws AppException {
/*  856 */     List<Ad11DTO> list = null;
/*  857 */     if (ead001s != null && ead001s.size() > 0) {
/*  858 */       list = new LinkedList<Ad11DTO>();
/*  859 */       for (Long ead001 : ead001s) {
/*  860 */         Ad11DTO dto = getFinanceanteDefray(ead001);
/*  861 */         if (dto == null)
/*      */           continue; 
/*  863 */         list.add(dto);
/*      */       } 
/*      */     } else {
/*  866 */       throw new AppException("涓嶅瓨鍦ㄧ浉搴旇储鍔″簲浠樻暟鎹?);
/*      */     } 
/*  868 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Ad11DTO getFinanceanteDefray(Long ead001) throws AppException {
/*  878 */     HBSession session = HBUtil.getHBSession();
/*  879 */     Ad11 ad11 = (Ad11)session.get(Ad11.class, ead001);
/*  880 */     Ad11DTO dto = null;
/*  881 */     if (ad11 != null) {
/*  882 */       dto = new Ad11DTO();
/*  883 */       CopyIgnoreProperty.copy(ad11, dto);
/*      */     } else {
/*  885 */       throw new AppException("涓嶅瓨鍦ㄧ浉搴旇储鍔″簲浠樻暟鎹?);
/*      */     } 
/*  887 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/*  898 */     HBSession session = HBUtil.getHBSession();
/*  899 */     CommonQueryBS query = new CommonQueryBS();
/*  900 */     query.setConnection(session.connection());
/*  901 */     String sql = "select  a.ead027,a.ead001,a.aaa157,b.aaa007,b.aad006,a.ead018,a.ead130,a.ead167  from ad12 a, aa16 b where a.aaa157 = b.aaa157 and a.ead001 = " + 
/*  902 */       ead001;
/*  903 */     query.setQuerySQL(sql);
/*  904 */     List<DisposablePaymentDetailDTO> list = null;
/*  905 */     Vector<?> vector = query.query();
/*  906 */     Iterator<?> iterator = vector.iterator();
/*  907 */     if (iterator.hasNext()) {
/*  908 */       list = new LinkedList<DisposablePaymentDetailDTO>();
/*  909 */       while (iterator.hasNext()) {
/*  910 */         DisposablePaymentDetailDTO dto = new DisposablePaymentDetailDTO();
/*  911 */         HashMap tmp = (HashMap)iterator.next();
/*  912 */         if (tmp.get("aad006") != null)
/*  913 */           dto.setAad006(tmp.get("aad006").toString()); 
/*  914 */         if (tmp.get("aaa007") != null)
/*  915 */           dto.setAaa007(tmp.get("aaa007").toString()); 
/*  916 */         if (tmp.get("aaa157") != null)
/*  917 */           dto.setAaa157(tmp.get("aaa157").toString()); 
/*  918 */         if (tmp.get("ead001") != null)
/*  919 */           dto.setEad001(Long.valueOf(tmp.get("ead001").toString())); 
/*  920 */         if (tmp.get("ead018") != null)
/*  921 */           dto.setEad018(Double.valueOf(tmp.get("ead018").toString())); 
/*  922 */         if (tmp.get("ead027") != null)
/*  923 */           dto.setEad027(Long.valueOf(tmp.get("ead027").toString())); 
/*  924 */         if (tmp.get("ead130") != null)
/*  925 */           dto.setEad130(tmp.get("ead130").toString()); 
/*  926 */         if (tmp.get("ead167") != null)
/*  927 */           dto.setEad167(tmp.get("ead167").toString()); 
/*  928 */         list.add(dto);
/*      */       } 
/*      */     } 
/*  931 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ad11DTO> checkCCBPay(List<Ad11DTO> list) throws AppException {
/*  942 */     List<Ad11DTO> list_return = new ArrayList<Ad11DTO>();
/*  943 */     HBSession sess = HBUtil.getHBSession();
/*  944 */     Query query = null;
/*  945 */     for (Ad11DTO ad11DTO : list) {
/*  946 */       query = sess.createQuery("select count(a) from Adc1 a, Adc2 b where a.ead184=b.ead184 and a.aae117<>'3' and b.ead001=:ead001");
/*  947 */       query.setLong("ead001", ad11DTO.getEad001().longValue());
/*  948 */       int num = Integer.valueOf(query.list().get(0).toString()).intValue();
/*  949 */       if (num < 1) {
/*  950 */         list_return.add(ad11DTO);
/*      */       }
/*      */     } 
/*  953 */     return list_return;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String createSql(Long aac001, Long aaz001, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/*  967 */     StringBuffer sql = new StringBuffer();
/*  968 */     sql.append("SELECT /*+rule*/  distinct a.ead001,a.aaa121,a.aae002,a.aaz001,e.aab004,a.aac001,c.aac003,a.aae145,a.ead031,sbp_public.f_Get_Codeview('AAE008',a.aae008) aae008,a.aae010,trim(a.aae009) aae009,a.aae011,a.aae036, a.aae117 FROM ad11 a LEFT JOIN ae10 e ON  a.aaz001 = e.aaz001 LEFT JOIN ac01 c ON a.aac001 = c.aac001 ");
/*      */ 
/*      */     
/*  971 */     sql.append(" where not exists (select 1 from ad11 b where a.ead001 = b.ead001 and Sbp_Public.f_Isbeingintersection('I10009,I10014',a.aaa121,',')=1  and b.aae117 ='0' and b.aae145 ='0' and (b.aae008 is null or b.aae009 is null or b.aae010 is null)) ");
/*      */ 
/*      */     
/*  974 */     if (aaa121 != null && !aaa121.trim().equals("")) {
/*  975 */       aaa121 = aaa121.replaceAll("'", "'");
/*  976 */       sql.append(" and Sbp_Public.f_Isbeingintersection('" + aaa121 + "',a.aaa121,',')=1 ");
/*      */     } 
/*  978 */     if (aae117 != null && !aae117.trim().equals("")) {
/*  979 */       aae117 = aae117.replaceAll("'", "'");
/*  980 */       sql.append(" and a.aae117 ='");
/*  981 */       sql.append(aae117);
/*  982 */       sql.append("'");
/*      */     } 
/*  984 */     if (aac001 != null && aac001.longValue() != -1L) {
/*  985 */       sql.append(" and a.aac001 =");
/*  986 */       sql.append(aac001);
/*      */     } 
/*  988 */     if (aaz001 != null && aaz001.longValue() != -1L) {
/*  989 */       sql.append(" and a.aaz001 =");
/*  990 */       sql.append(aaz001);
/*      */     } 
/*  992 */     if (begin_date != null && end_date != null && !begin_date.equals("") && !end_date.equals("")) {
/*  993 */       begin_date = begin_date.replaceAll("'", "'");
/*  994 */       end_date = end_date.replaceAll("'", "'");
/*  995 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('");
/*  996 */       sql.append(begin_date);
/*  997 */       sql.append("','yyyy-mm-dd') and to_date('");
/*  998 */       sql.append(end_date);
/*  999 */       sql.append("','yyyy-mm-dd')");
/*      */     }
/* 1001 */     else if (begin_date != null && !begin_date.equals("") && (end_date == null || end_date.equals(""))) {
/* 1002 */       begin_date = begin_date.replaceAll("'", "'");
/* 1003 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') >= to_date('");
/* 1004 */       sql.append(begin_date);
/* 1005 */       sql.append("','yyyy-mm-dd')");
/*      */     }
/* 1007 */     else if ((begin_date == null || begin_date.equals("")) && end_date != null && !end_date.equals("")) {
/* 1008 */       end_date = end_date.replaceAll("'", "'");
/* 1009 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') <= to_date('");
/* 1010 */       sql.append(end_date);
/* 1011 */       sql.append("','yyyy-mm-dd')");
/*      */     } 
/* 1013 */     return sql.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ad11DTO> getFinanceanteDefray(Long aac001, Long aaz001, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/* 1028 */     HBSession session = HBUtil.getHBSession();
/* 1029 */     CommonQueryBS query = new CommonQueryBS();
/* 1030 */     query.setConnection(session.connection());
/* 1031 */     query.setQuerySQL(createSql(aac001, aaz001, aaa121, aae117, begin_date, end_date));
/* 1032 */     List<Ad11DTO> list = null;
/* 1033 */     Vector<?> vector = query.query();
/* 1034 */     Iterator<?> iterator = vector.iterator();
/* 1035 */     if (iterator.hasNext()) {
/* 1036 */       list = new LinkedList<Ad11DTO>();
/* 1037 */       while (iterator.hasNext()) {
/* 1038 */         Ad11DTO dto = new Ad11DTO();
/* 1039 */         HashMap tmp = (HashMap)iterator.next();
/* 1040 */         if (tmp.get("aaa121") != null)
/* 1041 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/* 1042 */         if (tmp.get("aac001") != null)
/* 1043 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString())); 
/* 1044 */         if (tmp.get("aac003") != null)
/* 1045 */           dto.setAac003(tmp.get("aac003").toString()); 
/* 1046 */         if (tmp.get("aae002") != null)
/* 1047 */           dto.setAae002(Long.valueOf(tmp.get("aae002").toString())); 
/* 1048 */         if (tmp.get("aae008") != null)
/* 1049 */           dto.setAae008(tmp.get("aae008").toString()); 
/* 1050 */         if (tmp.get("aae009") != null)
/* 1051 */           dto.setAae009(tmp.get("aae009").toString()); 
/* 1052 */         if (tmp.get("aae010") != null)
/* 1053 */           dto.setAae010(tmp.get("aae010").toString()); 
/* 1054 */         if (tmp.get("aae011") != null)
/* 1055 */           dto.setAae011(tmp.get("aae011").toString()); 
/* 1056 */         if (tmp.get("aae117") != null)
/* 1057 */           dto.setAae117(tmp.get("aae117").toString()); 
/* 1058 */         if (tmp.get("aae145") != null)
/* 1059 */           dto.setAae145(tmp.get("aae145").toString()); 
/* 1060 */         if (tmp.get("aaz001") != null)
/* 1061 */           dto.setAaz001(Long.valueOf(tmp.get("aaz001").toString())); 
/* 1062 */         if (tmp.get("ead001") != null)
/* 1063 */           dto.setEad001(Long.valueOf(tmp.get("ead001").toString())); 
/* 1064 */         if (tmp.get("ead031") != null)
/* 1065 */           dto.setEad031(Double.valueOf(tmp.get("ead031").toString())); 
/* 1066 */         if (tmp.get("aaz107") != null)
/* 1067 */           dto.setAac003(tmp.get("aac003").toString()); 
/* 1068 */         if (tmp.get("aab004") != null)
/* 1069 */           dto.setAab004(tmp.get("aab004").toString()); 
/* 1070 */         if (tmp.get("aae036") != null)
/* 1071 */           dto.setAae036(tmp.get("aae036").toString()); 
/* 1072 */         list.add(dto);
/*      */       } 
/*      */     } 
/* 1075 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Long> getEad001(Ad11DTO dto) throws AppException {
/* 1086 */     HBSession session = HBUtil.getHBSession();
/* 1087 */     Query query = session.createQuery("select a.ead001 from Ad11 a where a.aaa121 =:aaa121 and a.aae002 =:aae002 and a.aae008 =:aae008 and a.aae117 =:aae117");
/*      */     
/* 1089 */     query.setString("aaa121", dto.getAaa121());
/* 1090 */     query.setLong("aae002", dto.getAae002().longValue());
/* 1091 */     query.setString("aae008", dto.getAae008());
/* 1092 */     query.setString("aae117", dto.getAae117());
/* 1093 */     return query.list();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ad11DTO> getFinanceanteDefray(Long aaz107, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/* 1267 */     HBSession session = HBUtil.getHBSession();
/* 1268 */     CommonQueryBS query = new CommonQueryBS();
/* 1269 */     query.setConnection(session.connection());
/* 1270 */     query.setQuerySQL(createSql(aaz107, aaa121, aae117, begin_date, end_date));
/* 1271 */     List<Ad11DTO> list = null;
/* 1272 */     Vector<?> vector = query.query();
/* 1273 */     Iterator<?> iterator = vector.iterator();
/* 1274 */     if (iterator.hasNext()) {
/* 1275 */       list = new LinkedList<Ad11DTO>();
/* 1276 */       while (iterator.hasNext()) {
/* 1277 */         Ad11DTO dto = new Ad11DTO();
/* 1278 */         HashMap tmp = (HashMap)iterator.next();
/* 1279 */         if (tmp.get("aaa121") != null)
/* 1280 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/* 1281 */         if (tmp.get("aac001") != null)
/* 1282 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString())); 
/* 1283 */         if (tmp.get("aae002") != null)
/* 1284 */           dto.setAae002(Long.valueOf(tmp.get("aae002").toString())); 
/* 1285 */         if (tmp.get("aae008") != null)
/* 1286 */           dto.setAae008(tmp.get("aae008").toString()); 
/* 1287 */         if (tmp.get("aae009") != null)
/* 1288 */           dto.setAae009(tmp.get("aae009").toString()); 
/* 1289 */         if (tmp.get("aae010") != null)
/* 1290 */           dto.setAae010(tmp.get("aae010").toString()); 
/* 1291 */         if (tmp.get("aae011") != null)
/* 1292 */           dto.setAae011(tmp.get("aae011").toString()); 
/* 1293 */         if (tmp.get("aae117") != null)
/* 1294 */           dto.setAae117(tmp.get("aae117").toString()); 
/* 1295 */         if (tmp.get("aae145") != null)
/* 1296 */           dto.setAae145(tmp.get("aae145").toString()); 
/* 1297 */         if (tmp.get("aaz001") != null)
/* 1298 */           dto.setAaz001(Long.valueOf(tmp.get("aaz001").toString())); 
/* 1299 */         if (tmp.get("ead001") != null)
/* 1300 */           dto.setEad001(Long.valueOf(tmp.get("ead001").toString())); 
/* 1301 */         if (tmp.get("ead031") != null)
/* 1302 */           dto.setEad031(Double.valueOf(tmp.get("ead031").toString())); 
/* 1303 */         if (tmp.get("aac003") != null)
/* 1304 */           dto.setAac003(tmp.get("aac003").toString()); 
/* 1305 */         if (tmp.get("aae044") != null)
/* 1306 */           dto.setAab004(tmp.get("aae044").toString()); 
/* 1307 */         if (tmp.get("aaz107") != null)
/* 1308 */           dto.setAaz107(Long.valueOf(tmp.get("aaz107").toString())); 
/* 1309 */         list.add(dto);
/*      */       } 
/*      */     } 
/* 1312 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String createMzSql(Long aaz107, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/* 1326 */     StringBuffer sql = new StringBuffer();
/* 1327 */     sql.append("select distinct a.ead001,a.aaa121,a.aae002,a.aaz001,a.aac001,a.aae145,a.ead031,a.aae008,a.aae010,a.aae009,a.aae011,a.aae036,Sbp_Finance.f_Get_Aaz313(a.ead001,'AAZ107') aaz107, Sbp_Finance.f_Get_Aaz313(a.ead001,'AAE044') aae044,a.aae117 from ad11 a ,ad18 b where a.ead001 = b.ead001  ");
/*      */ 
/*      */     
/* 1330 */     if (aaa121 != null && !aaa121.trim().equals("")) {
/* 1331 */       sql.append(" and a.aaa121 ='");
/* 1332 */       sql.append(aaa121);
/* 1333 */       sql.append("'");
/*      */     } else {
/* 1335 */       sql.append(" and a.aaa121 in ('N10081','N10082','N10083') ");
/*      */     } 
/* 1337 */     if (aae117 != null && !aae117.trim().equals("")) {
/* 1338 */       aae117 = aae117.replaceAll("'", "'");
/* 1339 */       sql.append(" and a.aae117 ='");
/* 1340 */       sql.append(aae117);
/* 1341 */       sql.append("'");
/*      */     } 
/* 1343 */     if (aaz107 != null && aaz107.longValue() != -1L) {
/* 1344 */       sql.append(" and Sbp_Finance.f_Get_Aaz313(a.ead001,'AAZ107') =");
/* 1345 */       sql.append(aaz107);
/*      */     } 
/* 1347 */     if (begin_date != null && end_date != null && !begin_date.equals("") && !end_date.equals("")) {
/* 1348 */       begin_date = begin_date.replaceAll("'", "'");
/* 1349 */       end_date = end_date.replaceAll("'", "'");
/* 1350 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('");
/* 1351 */       sql.append(begin_date);
/* 1352 */       sql.append("','yyyy-mm-dd') and to_date('");
/* 1353 */       sql.append(end_date);
/* 1354 */       sql.append("','yyyy-mm-dd')");
/*      */     }
/* 1356 */     else if (begin_date != null && !begin_date.equals("") && (end_date == null || end_date.equals(""))) {
/* 1357 */       begin_date = begin_date.replaceAll("'", "'");
/* 1358 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') >= to_date('");
/* 1359 */       sql.append(begin_date);
/* 1360 */       sql.append("','yyyy-mm-dd')");
/*      */     }
/* 1362 */     else if ((begin_date == null || begin_date.equals("")) && end_date != null && !end_date.equals("")) {
/* 1363 */       end_date = end_date.replaceAll("'", "'");
/* 1364 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') <= to_date('");
/* 1365 */       sql.append(end_date);
/* 1366 */       sql.append("','yyyy-mm-dd')");
/*      */     } 
/* 1368 */     return sql.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String createSql(Long aaz107, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/* 1382 */     StringBuffer sql = new StringBuffer();
/* 1383 */     sql.append("select distinct a.ead001,a.aaa121,a.aae002,a.aaz001,a.aac001,a.aae145,a.ead031,a.aae008,a.aae010,a.aae009,a.aae011,a.aae036,Sbp_Finance.f_Get_Aaz313(a.ead001,'AAZ107') aaz107, Sbp_Finance.f_Get_Aaz313(a.ead001,'AAE044') aae044,a.aae117 from ad11 a ,ad18 b where a.ead001 = b.ead001 ");
/*      */ 
/*      */     
/* 1386 */     if (aaa121 != null && !aaa121.trim().equals("")) {
/* 1387 */       aaa121 = aaa121.replaceAll("'", "'");
/* 1388 */       sql.append(" and Sbp_Public.f_Isbeingintersection('" + aaa121 + "',a.aaa121,',')=1 ");
/*      */     } 
/* 1390 */     if (aae117 != null && !aae117.trim().equals("")) {
/* 1391 */       aae117 = aae117.replaceAll("'", "'");
/* 1392 */       sql.append(" and a.aae117 ='");
/* 1393 */       sql.append(aae117);
/* 1394 */       sql.append("'");
/*      */     } 
/* 1396 */     if (aaz107 != null && aaz107.longValue() != -1L) {
/* 1397 */       sql.append(" and Sbp_Finance.f_Get_Aaz313(a.ead001,'AAZ107') =");
/* 1398 */       sql.append(aaz107);
/*      */     } 
/* 1400 */     if (begin_date != null && end_date != null && !begin_date.equals("") && !end_date.equals("")) {
/* 1401 */       begin_date = begin_date.replaceAll("'", "'");
/* 1402 */       end_date = end_date.replaceAll("'", "'");
/* 1403 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') between to_date('");
/* 1404 */       sql.append(begin_date);
/* 1405 */       sql.append("','yyyy-mm-dd') and to_date('");
/* 1406 */       sql.append(end_date);
/* 1407 */       sql.append("','yyyy-mm-dd')");
/*      */     }
/* 1409 */     else if (begin_date != null && !begin_date.equals("") && (end_date == null || end_date.equals(""))) {
/* 1410 */       begin_date = begin_date.replaceAll("'", "'");
/* 1411 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') >= to_date('");
/* 1412 */       sql.append(begin_date);
/* 1413 */       sql.append("','yyyy-mm-dd')");
/*      */     }
/* 1415 */     else if ((begin_date == null || begin_date.equals("")) && end_date != null && !end_date.equals("")) {
/* 1416 */       end_date = end_date.replaceAll("'", "'");
/* 1417 */       sql.append(" and to_date(to_char(a.aae036,'yyyy-mm-dd'),'yyyy-mm-dd') <= to_date('");
/* 1418 */       sql.append(end_date);
/* 1419 */       sql.append("','yyyy-mm-dd')");
/*      */     } 
/* 1421 */     return sql.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ad11DTO> getFinanceanteDefray(String aae008, String aaa121, String aae117, Long aae002) throws AppException {
/* 1435 */     HBSession session = HBUtil.getHBSession();
/* 1436 */     CommonQueryBS query = new CommonQueryBS();
/* 1437 */     query.setConnection(session.connection());
/* 1438 */     query.setQuerySQL(createSql(aae008, aaa121, aae117, aae002));
/* 1439 */     List<Ad11DTO> list = null;
/* 1440 */     Vector<?> vector = query.query();
/* 1441 */     Iterator<?> iterator = vector.iterator();
/* 1442 */     if (iterator.hasNext()) {
/* 1443 */       list = new LinkedList<Ad11DTO>();
/* 1444 */       while (iterator.hasNext()) {
/* 1445 */         Ad11DTO dto = new Ad11DTO();
/* 1446 */         HashMap tmp = (HashMap)iterator.next();
/* 1447 */         if (tmp.get("aaa121") != null)
/* 1448 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/* 1449 */         if (tmp.get("aae002") != null)
/* 1450 */           dto.setAae002(Long.valueOf(tmp.get("aae002").toString())); 
/* 1451 */         if (tmp.get("aae008") != null)
/* 1452 */           dto.setAae008(tmp.get("aae008").toString()); 
/* 1453 */         if (tmp.get("aae117") != null)
/* 1454 */           dto.setAae117(tmp.get("aae117").toString()); 
/* 1455 */         if (tmp.get("ead031") != null)
/* 1456 */           dto.setEad031(Double.valueOf(tmp.get("ead031").toString())); 
/* 1457 */         list.add(dto);
/*      */       } 
/*      */     } 
/* 1460 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ad11DTO> getFinanceanteDefray2(String aae008, String aaa121, String aae117, Long aae002) throws AppException {
/* 1473 */     HBSession session = HBUtil.getHBSession();
/* 1474 */     CommonQueryBS query = new CommonQueryBS();
/* 1475 */     query.setConnection(session.connection());
/* 1476 */     query.setQuerySQL(createSqls(aae008, aaa121, aae117, aae002));
/* 1477 */     List<Ad11DTO> list = null;
/* 1478 */     Vector<?> vector = query.query();
/* 1479 */     Iterator<?> iterator = vector.iterator();
/* 1480 */     if (iterator.hasNext()) {
/* 1481 */       list = new LinkedList<Ad11DTO>();
/* 1482 */       while (iterator.hasNext()) {
/* 1483 */         Ad11DTO dto = new Ad11DTO();
/* 1484 */         HashMap tmp = (HashMap)iterator.next();
/*      */         
/* 1486 */         dto.setAaa121(aaa121);
/* 1487 */         if (tmp.get("aae002") != null)
/* 1488 */           dto.setAae002(Long.valueOf(tmp.get("aae002").toString())); 
/* 1489 */         if (tmp.get("aae008") != null)
/* 1490 */           dto.setAae008(tmp.get("aae008").toString()); 
/* 1491 */         if (tmp.get("aae117") != null)
/* 1492 */           dto.setAae117("0"); 
/* 1493 */         if (tmp.get("ead031") != null)
/* 1494 */           dto.setEad031(Double.valueOf(tmp.get("ead031").toString())); 
/* 1495 */         list.add(dto);
/*      */       } 
/*      */     } 
/* 1498 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String createSql(String aae008, String aaa121, String aae117, Long aae002) throws AppException {
/* 1510 */     StringBuffer sql = new StringBuffer();
/* 1511 */     sql.append("SELECT   a.aaa121,a.aae002,sum(a.ead031) ead031,a.aae008,a.Aae117 FROM ad11 a");
/* 1512 */     sql.append(" where 1 = 1 ");
/* 1513 */     if (aaa121 != null && !aaa121.trim().equals("")) {
/* 1514 */       aaa121 = aaa121.replaceAll("'", "'");
/* 1515 */       sql.append(" and Sbp_Public.f_Isbeingintersection('" + aaa121 + "',a.aaa121,',')=1 ");
/*      */     } 
/* 1517 */     if (aae117 != null && !aae117.trim().equals("")) {
/* 1518 */       aae117 = aae117.replaceAll("'", "'");
/* 1519 */       sql.append(" and a.aae117 ='");
/* 1520 */       sql.append(aae117);
/* 1521 */       sql.append("'");
/*      */     } 
/* 1523 */     if (aae008 != null && !aae008.trim().equals("")) {
/* 1524 */       aae008 = aae008.replaceAll("'", "'");
/* 1525 */       sql.append(" and a.aae008 = '");
/* 1526 */       sql.append(aae008);
/* 1527 */       sql.append("'");
/*      */     } 
/* 1529 */     if (aae002 != null && aae002.longValue() != 0L) {
/* 1530 */       sql.append(" and a.aae002 = ");
/* 1531 */       sql.append(aae002);
/*      */     } 
/* 1533 */     sql.append("  Group By a.aaa121,a.aae002,a.aae008 ,a.aae117");
/* 1534 */     return sql.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected String createSqls(String aae008, String aaa121, String aae117, Long aae002) throws AppException {
/* 1546 */     StringBuffer sql = new StringBuffer();
/* 1547 */     if (aaa121.equals("I99999")) {
/* 1548 */       sql.append("SELECT   a.aae002 aae002,sum(a.ac01) ead031,a.ac aae008,a.aae117 Aae117 FROM ad82 a");
/* 1549 */     } else if (aaa121.equals("I99998")) {
/* 1550 */       sql.append("SELECT a.aae002 aae002,sum(a.ac11) ead031,a.ac aae008,a.aae117 aae117   FROM ad80 a ");
/*      */     } else {
/* 1552 */       sql.append("SELECT a.aae002 aae002,sum(a.CA9) ead031,'' aae008,a.aae117 aae117   FROM ad83 a ");
/*      */     } 
/* 1554 */     sql.append(" where 1=1");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1559 */     if (aae117 != null && !aae117.trim().equals("")) {
/* 1560 */       aae117 = aae117.replaceAll("'", "'");
/* 1561 */       sql.append(" and a.aae117 ='");
/* 1562 */       sql.append(aae117);
/* 1563 */       sql.append("'");
/*      */     } 
/* 1565 */     if (aae008 != null && !aae008.trim().equals("")) {
/* 1566 */       aae008 = aae008.replaceAll("'", "'");
/* 1567 */       sql.append(" and a.aae008 = '");
/* 1568 */       sql.append(aae008);
/* 1569 */       sql.append("'");
/*      */     } 
/* 1571 */     if (aae002 != null && aae002.longValue() != 0L) {
/* 1572 */       sql.append(" and a.aae002 = ");
/* 1573 */       sql.append(aae002);
/*      */     } 
/* 1575 */     if (aaa121.equals("I99998") || aaa121.equals("I99999")) {
/* 1576 */       sql.append("  Group By a.aae002,a.ac,aae117");
/*      */     } else {
/* 1578 */       sql.append("  Group By a.aae002,aae117");
/*      */     } 
/* 1580 */     return sql.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSno(Long sno) {
/* 1587 */     this.sno = sno;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateAae117(Long ead001, String aae117) throws AppException {
/* 1596 */     HBSession sess = HBUtil.getHBSession();
/* 1597 */     Ad11 ad11 = (Ad11)sess.get(Ad11.class, ead001);
/* 1598 */     if (ad11 == null) {
/* 1599 */       throw new AppException("鎵句笉鍒拌储鍔″簲浠樹俊鎭紒");
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1612 */     ad11.setAae117(aae117);
/* 1613 */     sess.update(ad11);
/* 1614 */     sess.flush();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getPayNumber(String aaa121) throws AppException {
/* 1626 */     HBSession sess = HBUtil.getHBSession();
/* 1627 */     Long aae002 = Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L);
/* 1628 */     SQLQuery sqlquery = sess.createSQLQuery("Select nvl(Max(a.ead050),0) From ad52 a,aa50 b,ae02 c Where c.aaa121=:aaa121 And to_char(c.aae217,'yyyymm')=:aae002 And b.aaz002=c.aaz002 And a.aaz308=b.aaz308");
/* 1629 */     sqlquery.setParameter("aaa121", aaa121);
/* 1630 */     sqlquery.setParameter("aae002", aae002);
/* 1631 */     Long ead050 = Long.valueOf(sqlquery.uniqueResult().toString());
/* 1632 */     String type = "0";
/* 1633 */     if (ead050.longValue() == 0L) {
/* 1634 */       if (aaa121.equals("D10020")) {
/* 1635 */         type = "1";
/* 1636 */       } else if (aaa121.equals("D10021")) {
/* 1637 */         type = "2";
/* 1638 */       } else if (aaa121.equals("D10022")) {
/* 1639 */         type = "3";
/* 1640 */       } else if (aaa121.equals("D10023")) {
/* 1641 */         type = "4";
/* 1642 */       } else if (aaa121.equals("D10024")) {
/* 1643 */         type = "5";
/* 1644 */       } else if (aaa121.equals("D10036")) {
/* 1645 */         type = "6";
/*      */       } 
/* 1647 */       ead050 = Long.valueOf(String.valueOf(type) + "00001");
/*      */     } else {
/* 1649 */       ead050 = Long.valueOf(ead050.longValue() + 1L);
/*      */     } 
/* 1651 */     return ead050;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updatePayNunber(Long aaz002, Long ead050) throws AppException {
/* 1661 */     HBSession sess = HBUtil.getHBSession();
/* 1662 */     sess.flush();
/* 1663 */     Query query = sess.createQuery("select a from Ad52 a,Aa50 b where a.aaz308=b.aaz308 and b.aaz002=:aaz002").setLong("aaz002", aaz002.longValue());
/* 1664 */     List<Ad52> list = query.list();
/* 1665 */     for (Ad52 ad52 : list) {
/* 1666 */       ad52.setEad050(ead050);
/* 1667 */       sess.update(ad52);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\PublicDefrayal.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
