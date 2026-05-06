/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayforespecialoutpacientDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayforespecialoutpacientQueryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class PayforespecialoutpacientBS
/*     */   extends BSSupport
/*     */ {
/*     */   private String akc021;
/*     */   private Long aaz002;
/*     */   
/*     */   public String getAkc021() {
/*  30 */     return this.akc021;
/*     */   }
/*     */   public void setAkc021(String akc021) {
/*  33 */     this.akc021 = akc021;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PayforespecialoutpacientQueryDTO isEspPacient(Long aac001) throws AppException {
/*     */     Integer ybnd;
/*     */     Long startDate, endDate;
/*  42 */     HBSession session = HBUtil.getHBSession();
/*  43 */     PayforespecialoutpacientQueryDTO pepqDTO = new PayforespecialoutpacientQueryDTO();
/*     */ 
/*     */ 
/*     */     
/*  47 */     String Rv_errmsg = null;
/*  48 */     Date sysDate = new Date(HBUtil.getSysdate().getTime());
/*  49 */     Connection conn = session.connection();
/*     */     
/*     */     try {
/*  52 */       CallableStatement proc = conn.prepareCall("{?=call Sim_Medpublic.F_Getmdyearbase(?,?)}");
/*  53 */       proc.setDate(2, sysDate);
/*  54 */       proc.registerOutParameter(1, 4);
/*  55 */       proc.registerOutParameter(3, 12);
/*  56 */       proc.execute();
/*  57 */       ybnd = Integer.valueOf(proc.getInt(1));
/*  58 */       Rv_errmsg = proc.getString(3);
/*  59 */     } catch (SQLException e) {
/*  60 */       throw new AppException(Rv_errmsg, e);
/*     */     } 
/*  62 */     pepqDTO.setYbnd(ybnd);
/*     */ 
/*     */     
/*     */     try {
/*  66 */       CallableStatement proc = conn.prepareCall("{call Sim_Medpublic.P_GetBeginEndDate(?,?,?,?,?)}");
/*  67 */       proc.setInt(1, ybnd.intValue());
/*  68 */       proc.registerOutParameter(2, 4);
/*  69 */       proc.registerOutParameter(3, 4);
/*  70 */       proc.registerOutParameter(4, 4);
/*  71 */       proc.registerOutParameter(5, 12);
/*  72 */       proc.execute();
/*  73 */       startDate = Long.valueOf(proc.getLong(2));
/*  74 */       endDate = Long.valueOf(proc.getLong(3));
/*  75 */       Integer i_errCode = Integer.valueOf(proc.getInt(4));
/*  76 */       if (i_errCode.intValue() < 0) {
/*  77 */         Rv_errmsg = proc.getString(5);
/*     */       }
/*  79 */     } catch (SQLException e) {
/*  80 */       throw new AppException(Rv_errmsg, e);
/*     */     } 
/*  82 */     pepqDTO.setStartDate(startDate);
/*  83 */     pepqDTO.setEndDate(endDate);
/*  84 */     pepqDTO.setDylb(this.akc021);
/*  85 */     return pepqDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PayforespecialoutpacientDTO queryExpense(PayforespecialoutpacientQueryDTO pqDTO) throws AppException {
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     StringBuffer sql = new StringBuffer();
/*  97 */     sql.append("from Kc24 a, Kc25 b, Kb01 c where a.aaz216 = b.aaz216 and a.aaz107 = c.aaz107 and a.aac001 =:aac001 and a.aka030 = '2' and b.aka077 = '0' ");
/*  98 */     sql.append("and a.aka130 in ('11', '12') and (b.ekz006 is null or (b.ekz006 is not null and exists(from Kci9 d where b.ekz006 = d.ekz009 ");
/*  99 */     sql.append("and d.aae016 = '2'))) and a.ake010 <= :endDate and a.ake010 >= :startDate ");
/* 100 */     List<?> kc24List = sess.createQuery(sql.toString())
/* 101 */       .setLong("aac001", pqDTO.getAac001().longValue())
/* 102 */       .setLong("startDate", DateUtil.strDateToNum(pqDTO.getStart()).longValue())
/* 103 */       .setLong("endDate", DateUtil.strDateToNum(pqDTO.getEnd()).longValue())
/* 104 */       .list();
/* 105 */     if (kc24List.isEmpty()) {
/* 106 */       throw new AppException("鎵句笉鍒扮粨绠椾俊鎭垨璇ヤ汉鍛樺凡鎶ラ攢!");
/*     */     }
/* 108 */     PayforespecialoutpacientDTO ppDTO = new PayforespecialoutpacientDTO();
/* 109 */     ppDTO.setKc24List(kc24List);
/* 110 */     return ppDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long saveEspInfo(PayforespecialoutpacientDTO ppDTO) throws AppException {
/* 119 */     HBSession sess = HBUtil.getHBSession();
/* 120 */     Kci9 kci9 = new Kci9();
/* 121 */     CopyIgnoreProperty.copy(ppDTO, kci9);
/* 122 */     kci9.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 123 */     kci9.setAae036(HBUtil.getSysdate());
/* 124 */     kci9.setAae016("0");
/* 125 */     kci9.setEkz009(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ009"))));
/* 126 */     kci9.setElc007(ppDTO.getEkd007());
/* 127 */     kci9.setAae001(Long.valueOf(ppDTO.getYbnd().longValue()));
/* 128 */     sess.save(kci9);
/*     */     
/* 130 */     String jsonstr = ppDTO.getGrid2Data();
/* 131 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 132 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 133 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 134 */       boolean checked = jObj.getBoolean("check");
/* 135 */       if (checked) {
/* 136 */         List<Kc25> kc25List = sess.createQuery("from Kc25 where aaz308=:aaz308").setLong("aaz308", jObj.getLong("aaz308")).list();
/* 137 */         Kc25 kc25 = kc25List.get(0);
/*     */ 
/*     */ 
/*     */         
/* 141 */         sess.update(kc25);
/*     */       } 
/*     */     } 
/* 144 */     return kci9.getAaz308();
/*     */   }
/*     */ 
/*     */   
/*     */   public Double updateExpense(Long aaz216, Long aaz217) throws AppException {
/*     */     Double zfje;
/* 150 */     String Rv_errmsg = null;
/* 151 */     HBSession session = HBUtil.getHBSession();
/* 152 */     Connection conn = session.connection();
/*     */     
/*     */     try {
/* 155 */       CallableStatement proc = conn.prepareCall("{call Sim_Medicare.P_UpdateLxbkb(?,?,?,?,?)}");
/* 156 */       proc.setLong(2, aaz216.longValue());
/* 157 */       proc.setLong(1, aaz217.longValue());
/* 158 */       proc.registerOutParameter(3, 8);
/* 159 */       proc.registerOutParameter(4, 4);
/* 160 */       proc.registerOutParameter(5, 12);
/* 161 */       proc.execute();
/* 162 */       zfje = Double.valueOf(proc.getDouble(3));
/* 163 */       Rv_errmsg = proc.getString(5);
/* 164 */     } catch (SQLException e) {
/* 165 */       throw new AppException(Rv_errmsg, e);
/*     */     } 
/* 167 */     return zfje;
/*     */   }
/*     */   public Long getAaz002() {
/* 170 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/* 173 */     this.aaz002 = aaz002;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayforespecialoutpacientBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
