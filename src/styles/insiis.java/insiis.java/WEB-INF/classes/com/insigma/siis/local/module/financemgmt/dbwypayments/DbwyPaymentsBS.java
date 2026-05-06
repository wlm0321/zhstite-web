/*     */ package WEB.com.insigma.siis.local.module.financemgmt.dbwypayments;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.TransferDetails;
/*     */ import com.insigma.siis.local.module.financemgmt.dbwypayments.DbwyPaymentsDto;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DbwyPaymentsBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Ad11DTO> getFinanceanteDefray(String aae117, String begin_date, String end_date, String parm, String aab301, String aaa121_s, String aac001) throws AppException {
/*  28 */     HBSession session = HBUtil.getHBSession();
/*  29 */     CommonQueryBS query = new CommonQueryBS();
/*  30 */     query.setConnection(session.connection());
/*     */ 
/*     */ 
/*     */     
/*  34 */     String sql = new String(" ");
/*  35 */     String sqllx = new String(" ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  42 */     if ("".equals(aab301)) {
/*  43 */       sql = String.valueOf(sql) + " ";
/*     */     } else {
/*  45 */       sql = String.valueOf(sql) + " And  trim(Ad11.aae011)  In (Select aaa102 From aa10 Where aaa100='USER' And aaa105 = '" + aab301 + "'  )";
/*     */     } 
/*  47 */     if ("".equals(aaa121_s)) {
/*  48 */       sqllx = String.valueOf(sqllx) + " ";
/*     */     } else {
/*  50 */       sqllx = String.valueOf(sqllx) + " and SBp_Public.f_Isbeingintersection('" + aaa121_s + "',ad11.aaa121,',') = 1 ";
/*     */     } 
/*     */     
/*  53 */     if ("".equals(aac001)) {
/*  54 */       sql = String.valueOf(sql) + " ";
/*     */     } else {
/*  56 */       sql = String.valueOf(sql) + " And ac01.aac001='" + aac001 + "' ";
/*     */     } 
/*  58 */     String sql1 = "select ad11.Ead001, ad11.aae036,ad11.Aac001,ac01.aac003,ad11.Aae008,ad11.Aae009,ad11.Aae010,sum(ad11.Ead031) Ead031,ad11.aaa121  from ad11 ad11,ac01 ac01 where  ad11.aaa121 in ('K10088','K10098','N10018','N10019','N10020','N10012','K10030','K10099','K10073','K10003','K10007','K10204','M10001','M10003','K10057','K10074','A20024','A20224') and ad11.aac001 = ac01.aac001 and ad11.aae117 = '0' and to_char(ad11.aae036,'yyyymmdd') between '" + 
/*     */ 
/*     */       
/*  61 */       begin_date.replace("-", "").trim() + "' and '" + end_date.replace("-", "").trim() + "' " + 
/*  62 */       sqllx + 
/*  63 */       sql + 
/*  64 */       "group by ad11.Aac001,ad11.Aae008,ad11.Aae009,ad11.Aae010,ac01.aac003,ad11.Ead001, ad11.aae036,ad11.aaa121  order by Ead031 ";
/*  65 */     query.setQuerySQL(sql1);
/*  66 */     System.out.println(sql1);
/*     */     
/*  68 */     Vector<?> vector = query.query();
/*  69 */     Iterator<?> iterator = vector.iterator();
/*  70 */     List<Ad11DTO> list = null;
/*  71 */     if (iterator.hasNext()) {
/*  72 */       list = new LinkedList<Ad11DTO>();
/*  73 */       while (iterator.hasNext()) {
/*     */         
/*  75 */         Ad11DTO dto = new Ad11DTO();
/*  76 */         HashMap tmp = (HashMap)iterator.next();
/*  77 */         if (tmp.get("aac001") != null)
/*  78 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString())); 
/*  79 */         if (tmp.get("aac003") != null)
/*  80 */           dto.setAac003(tmp.get("aac003").toString()); 
/*  81 */         if (tmp.get("aae008") != null)
/*  82 */           dto.setAae008(tmp.get("aae008").toString()); 
/*  83 */         if (tmp.get("aae009") != null)
/*  84 */           dto.setAae009(tmp.get("aae009").toString()); 
/*  85 */         if (tmp.get("aae010") != null)
/*  86 */           dto.setAae010(tmp.get("aae010").toString()); 
/*  87 */         if (tmp.get("aae011") != null)
/*  88 */           dto.setAae011(tmp.get("aae011").toString()); 
/*  89 */         if (tmp.get("ead031") != null)
/*  90 */           dto.setEad031(Double.valueOf(tmp.get("ead031").toString())); 
/*  91 */         if (tmp.get("aaa121") != null)
/*  92 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/*  93 */         if (tmp.get("ead001") != null)
/*  94 */           dto.setEad001(Long.valueOf(tmp.get("ead001").toString())); 
/*  95 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  98 */     return list;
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
/*     */   public void save(DbwyPaymentsDto dto) throws AppException {
/* 110 */     HBSession session = HBUtil.getHBSession();
/* 111 */     CommonQueryBS query = new CommonQueryBS();
/* 112 */     query.setConnection(session.connection());
/* 113 */     query.setQuerySQL("select ad11.Ead001, ad11.aae036,ad11.Aac001,ac01.aac003,sbp_public.f_Get_Codeview('AAE008',ad11.Aae008) aae008,aae008 aae008code,ad11.Aae009,ad11.Aae010,sum(ad11.Ead031) Ead031,'0' bh,ad11.aaa121,Decode(ad11.Aae008, '5000', '0', '1') aae008s from ad11 ad11,ac01 ac01 where  ad11.aaa121 in ('K10088','K10098','N10018','N10019','N10020','N10012','K10030','K10099','K10073','K10003','K10007','K10204','M10001','M10003','K10057','K10074','A20024','A20224') and ad11.aac001 = ac01.aac001 and ad11.aae117 = '0' and ad11.ead001 in ( " + 
/*     */         
/* 115 */         dto.getEzd001s() + 
/*     */         
/* 117 */         ") group by ad11.Aac001,ad11.Aae008,ad11.Aae009,ad11.Aae010,ac01.aac003,ad11.Ead001, ad11.aae036,ad11.aaa121 order by Ead031 ");
/*     */     
/* 119 */     Vector<?> vector = query.query();
/* 120 */     Iterator<?> iterator = vector.iterator();
/*     */ 
/*     */     
/* 123 */     Long ead050_1 = Long.valueOf(1L);
/* 124 */     if (iterator.hasNext()) {
/* 125 */       while (iterator.hasNext()) {
/*     */ 
/*     */         
/* 128 */         Long aac001 = Long.valueOf(0L);
/* 129 */         String aac003 = "";
/*     */         
/* 131 */         Long aaz001 = Long.valueOf(0L);
/* 132 */         String aae008 = "";
/* 133 */         String aae008s = "";
/* 134 */         String aae009 = "";
/* 135 */         String aae010 = "";
/* 136 */         double ead031 = 0.0D;
/* 137 */         String ead001all = "";
/* 138 */         String bh = "";
/* 139 */         String aaa121 = "";
/* 140 */         String aae008code = "";
/* 141 */         HashMap tmp = (HashMap)iterator.next();
/* 142 */         if (tmp.get("aac001") != null)
/* 143 */           aac001 = Long.valueOf(tmp.get("aac001").toString()); 
/* 144 */         if (tmp.get("aac003") != null)
/* 145 */           aac003 = tmp.get("aac003").toString(); 
/* 146 */         if (tmp.get("aaz001") != null)
/* 147 */           aaz001 = Long.valueOf(tmp.get("aaz001").toString()); 
/* 148 */         if (tmp.get("aae008") != null)
/* 149 */           aae008 = tmp.get("aae008").toString(); 
/* 150 */         if (tmp.get("aae009") != null)
/* 151 */           aae009 = tmp.get("aae009").toString(); 
/* 152 */         if (tmp.get("aae010") != null)
/* 153 */           aae010 = tmp.get("aae010").toString(); 
/* 154 */         if (tmp.get("ead031") != null)
/* 155 */           ead031 = Double.valueOf(tmp.get("ead031").toString()).doubleValue(); 
/* 156 */         if (tmp.get("ead001") != null)
/* 157 */           ead001all = tmp.get("ead001").toString(); 
/* 158 */         if (tmp.get("bh") != null)
/* 159 */           bh = tmp.get("bh").toString(); 
/* 160 */         if (tmp.get("aae008s") != null)
/* 161 */           aae008s = tmp.get("aae008s").toString(); 
/* 162 */         if (tmp.get("aaa121") != null)
/* 163 */           aaa121 = tmp.get("aaa121").toString(); 
/* 164 */         if (tmp.get("aae008code") != null) {
/* 165 */           aae008code = tmp.get("aae008code").toString();
/*     */         }
/* 167 */         TransferDetails details = new TransferDetails();
/* 168 */         String[] ead001s = ead001all.split(",");
/* 169 */         for (int i = 0; i < ead001s.length; i++) {
/* 170 */           Ad11 ad11 = (Ad11)session.get(Ad11.class, Long.valueOf(ead001s[i]));
/* 171 */           ad11.setAae117("7");
/* 172 */           session.update(ad11);
/*     */         } 
/*     */         
/* 175 */         details.setId(Long.valueOf(HBUtil.getSequence("sq_transfer_details")));
/* 176 */         details.setOrderNo(String.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMddHHmmss")) + autoGenericCode(HBUtil.getSequence("Sq_Orderno"), 6));
/*     */         
/* 178 */         details.setPayAccount("231000003593833000008");
/* 179 */         details.setPayAccountName("鍢夊叴甯傚尰鐤椾繚闄╂湇鍔′腑蹇冨尰淇濆熀閲戞敮鍑烘埛");
/* 180 */         details.setRecAccount(aae010);
/* 181 */         details.setRecAccountName(aae009);
/* 182 */         details.setRecAccountOpenBank(aae008);
/* 183 */         details.setRecBankType(aae008s);
/* 184 */         details.setPayAmount(Double.valueOf(ead031));
/* 185 */         details.setPayUse(String.valueOf(aac003) + "-澶х梾鏃犲咖" + ead050_1);
/* 186 */         details.setPayRem(String.valueOf(aac003) + "-澶х梾鏃犲咖" + ead050_1);
/* 187 */         ead050_1 = Long.valueOf(ead050_1.longValue() + 1L);
/*     */         
/* 189 */         String bankNo = getAa10("BANKNO", aae008code);
/* 190 */         if ("".equals(bankNo)) {
/* 191 */           throw new AppException("鏈壘鍒? + aae008code + "鑱旇鍙蜂俊鎭?");
/*     */         }
/* 193 */         details.setUnionBankNo(bankNo);
/* 194 */         if ("K10088".equals(aaa121) || "K10098".equals(aaa121)) {
/* 195 */           details.setTranMate("0");
/*     */         } else {
/* 197 */           details.setTranMate("1");
/*     */         } 
/* 199 */         details.setStateOfPayment("1");
/* 200 */         details.setBatchNo("0");
/* 201 */         details.setEad001(Long.valueOf(ead001all));
/* 202 */         details.setGeneratedTime(HBUtil.getSysdate());
/* 203 */         session.save(details);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String autoGenericCode(String code, int num) {
/* 215 */     String result = "";
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 220 */     result = String.format("%0" + num + "d", new Object[] { Integer.valueOf(Integer.parseInt(code) + 1) });
/*     */     
/* 222 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAa10(String aaa100, String aaa102) throws AppException {
/* 231 */     Aa10 aa01 = new Aa10();
/* 232 */     HBSession session = HBUtil.getHBSession();
/* 233 */     Query query = session.createQuery(" from Aa10 where aaa100 =:aaa100 and aaa102 =:aaa102  ");
/* 234 */     query.setString("aaa100", aaa100);
/* 235 */     query.setString("aaa102", aaa102);
/* 236 */     aa01 = (Aa10)query.uniqueResult();
/* 237 */     return aa01.getAaa105();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\dbwypayments\DbwyPaymentsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
