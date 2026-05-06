/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.entity.Aa05;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CooperativeMedFundCalcDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*     */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class CooperativeMedFundCalcBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  33 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  37 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getMoneyByAaz289(Long aaz289, String nd) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     Query query = sess.createQuery("from Aa05 a where a.aaz289=:aaz289 and substr(a.aae041,1,4)=:nd ");
/*  50 */     query.setLong("aaz289", aaz289.longValue());
/*  51 */     query.setString("nd", nd);
/*     */     
/*  53 */     List<Aa05> aa05List = query.list();
/*  54 */     if (aa05List.size() > 0) {
/*  55 */       if (aa05List.size() > 1) {
/*  56 */         throw new AppException("鑾峰彇寰佺即瑙勫垯淇℃伅鍑洪敊");
/*     */       }
/*  58 */       return ((Aa05)aa05List.get(0)).getEaa007();
/*     */     } 
/*     */     
/*  61 */     throw new AppException("鑾峰彇寰佺即瑙勫垯淇℃伅鍑洪敊");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CooperativeMedFundCalcDTO> loadInsureInfo(Long aaz001, Long aac001, String eac132, String aae135, Long nd) throws AppException {
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     if (nd == null) {
/*  71 */       throw new AppException("缂磋垂骞村害鏈夎");
/*     */     }
/*  73 */     StringBuffer sql = new StringBuffer("select c.eaz088,b.eac001,b.aac003,b.aae135,a.aac001, a.aaz159,a.aaz157,a.aaz289,c.eac132,d.eaa013 from ac20 a, ac01 b, acn2 c,aa05 d  where a.aaz289=d.aaz289 and (to_number(to_char(" + 
/*     */         
/*  75 */         nd + ")||'01') between d.aae041 and d.aae042) And a.aac001 = b.aac001 and a.aac001 = c.aac001(+) " + 
/*  76 */         " and a.aae140 = '25' and a.aac031 = '1'" + 
/*  77 */         " and not exists (select 1 from ac43 m " + 
/*  78 */         " where m.aac001=a.aac001 and m.aae140='25' " + 
/*  79 */         " and substr(m.aae002,0,4)=" + nd + 
/*  80 */         " and m.aae017='0') and not Exists (select 1 from ac45 h  where h.aac001=a.aac001 and h.aae140='25' And Substr(h.eaz036,0,4)=" + nd + "  ) ");
/*  81 */     if (aaz001 != null && aaz001.longValue() != 0L) {
/*  82 */       sql.append(" and a.aaz001=");
/*  83 */       sql.append(aaz001);
/*     */     } 
/*  85 */     if (aac001 != null && aac001.longValue() != 0L) {
/*  86 */       sql.append(" and a.aac001=");
/*  87 */       sql.append(aac001);
/*     */     } 
/*     */     
/*  90 */     if (eac132 != null && !"".equals(eac132.trim())) {
/*  91 */       sql.append(" and trim(c.eac132)='");
/*  92 */       sql.append(eac132.trim());
/*  93 */       sql.append("' ");
/*     */     } 
/*  95 */     if (aae135 != null && !"".equals(aae135.trim())) {
/*  96 */       sql.append(" and b.aae135='");
/*  97 */       sql.append(aae135.trim());
/*  98 */       sql.append("' ");
/*     */     } 
/* 100 */     sql.append(" order by c.eaz088, b.aae006");
/*     */     
/* 102 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 103 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 104 */     List<CooperativeMedFundCalcDTO> list = new ArrayList<CooperativeMedFundCalcDTO>();
/* 105 */     while (ite.hasNext()) {
/* 106 */       CooperativeMedFundCalcDTO dto = new CooperativeMedFundCalcDTO();
/* 107 */       Object[] obj = ite.next();
/* 108 */       if (obj[0] != null)
/* 109 */         dto.setEaz088(obj[0].toString()); 
/* 110 */       if (obj[1] != null)
/* 111 */         dto.setEac001(obj[1].toString()); 
/* 112 */       if (obj[2] != null)
/* 113 */         dto.setAac003(obj[2].toString()); 
/* 114 */       if (obj[3] != null)
/* 115 */         dto.setAae135(obj[3].toString()); 
/* 116 */       if (obj[4] != null)
/* 117 */         dto.setAac001(Long.valueOf(obj[4].toString())); 
/* 118 */       if (obj[5] != null)
/* 119 */         dto.setAaz159(Long.valueOf(obj[5].toString())); 
/* 120 */       if (obj[6] != null)
/* 121 */         dto.setAaz157(Long.valueOf(obj[6].toString())); 
/* 122 */       if (obj[7] != null)
/* 123 */         dto.setAaz289(Long.valueOf(obj[7].toString())); 
/* 124 */       if (obj[8] != null)
/* 125 */         dto.setEac132(obj[8].toString()); 
/* 126 */       if (obj[9] != null)
/* 127 */         dto.setEaa013(Double.valueOf(obj[9].toString())); 
/* 128 */       dto.setAaz001(aaz001);
/* 129 */       list.add(dto);
/*     */     } 
/* 131 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save(CooperativeMedFundCalcDTO dto) throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     Long begin = Long.valueOf(dto.getNd().longValue() * 100L + 1L);
/* 142 */     Long end = Long.valueOf(dto.getNd().longValue() * 100L + 12L);
/* 143 */     Ac45 ac45 = new Ac45();
/* 144 */     ac45.setAaz308(dto.getAaz308());
/* 145 */     ac45.setAaa121("N20008");
/* 146 */     ac45.setAaz157(dto.getAaz157());
/* 147 */     ac45.setAaz159(dto.getAaz159());
/* 148 */     ac45.setAaz001(dto.getAaz001());
/* 149 */     ac45.setAac001(dto.getAac001());
/* 150 */     ac45.setAae140("25");
/* 151 */     ac45.setAab033("3");
/* 152 */     ac45.setEaa035("2");
/* 153 */     ac45.setEaz133("1");
/* 154 */     ac45.setAaa115("1");
/* 155 */     ac45.setEaz036(begin);
/* 156 */     ac45.setEaz037(end);
/* 157 */     ac45.setEac003(Long.valueOf(12L));
/*     */     
/* 159 */     ac45.setAic020(Double.valueOf(0.0D));
/* 160 */     ac45.setEaa048(Double.valueOf(0.0D));
/* 161 */     Query query = sess
/* 162 */       .createQuery("from Aa05 a where a.aaz289=:aaz289 and :begin between a.aae041 and a.aae042");
/* 163 */     query.setLong("aaz289", dto.getAaz289().longValue());
/* 164 */     query.setLong("begin", begin.longValue());
/* 165 */     Aa05 aa05 = (Aa05)query.uniqueResult();
/* 166 */     ac45.setAae020(aa05.getEaa010());
/* 167 */     ac45.setAae021(Double.valueOf(0.0D));
/* 168 */     ac45.setAae022(aa05.getEaa007());
/* 169 */     ac45.setAae023(Double.valueOf(0.0D));
/* 170 */     ac45.setAae024(aa05.getEaa013());
/* 171 */     ac45.setAae025(Double.valueOf(0.0D));
/* 172 */     ac45.setAae026(Double.valueOf(0.0D));
/* 173 */     ac45.setAae027(Double.valueOf(0.0D));
/* 174 */     ac45.setAae028(Double.valueOf(0.0D));
/* 175 */     ac45.setAae029(Double.valueOf(0.0D));
/* 176 */     sess.save(ac45);
/*     */ 
/*     */     
/* 179 */     if (dto.getEac132() != null && !"".equals(dto.getEac132())) {
/* 180 */       Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 181 */       queryAcn2.setLong("aac001", dto.getAac001().longValue());
/* 182 */       List<Acn2> acn2List = queryAcn2.list();
/* 183 */       if (acn2List.size() > 0 && 
/* 184 */         !dto.getEac132().equals(((Acn2)acn2List.get(0)).getEac132())) {
/* 185 */         Acn2 acn2_1 = acn2List.get(0);
/* 186 */         Acn3 acn3 = new Acn3();
/* 187 */         CopyIgnoreProperty.copy(acn2_1, acn3);
/* 188 */         acn3.setAaz308(dto.getAaz308());
/* 189 */         sess.save(acn3);
/*     */         
/* 191 */         acn2_1.setEac132(dto.getEac132());
/* 192 */         sess.update(acn2_1);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 198 */     return null;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 202 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 204 */     CallableStatement proc = null;
/* 205 */     Long opseno = new Long(OpLogManager.getOpseno());
/*     */     try {
/* 207 */       proc = session
/* 208 */         .connection()
/* 209 */         .prepareCall(
/* 210 */           "{ call Sbp_Denizenmedicaremgmt.p_HZYLfundAudit(?,?,?,?,?,?) }");
/*     */       
/* 212 */       proc.setLong(1, aaz002.longValue());
/* 213 */       proc.setLong(2, opseno.longValue());
/* 214 */       proc.setString(3, "1");
/* 215 */       proc.setString(4, 
/* 216 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 217 */       proc.registerOutParameter(5, 4);
/* 218 */       proc.registerOutParameter(6, 12);
/* 219 */       proc.execute();
/* 220 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 221 */       String msg = proc.getString(6);
/*     */ 
/*     */       
/* 224 */       if (ret.intValue() == -1) {
/* 225 */         throw new AppException(msg);
/*     */       }
/* 227 */       session.flush();
/* 228 */       Adf2 adf2 = (Adf2)session.createQuery("from Adf2 a where a.opseno=:opseno").setLong("opseno", opseno.longValue()).uniqueResult();
/* 229 */       String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='CZ615CTRL'");
/* 230 */       if (CZ615CTRL.equals("1") && adf2.getEzd003().doubleValue() != 0.0D) {
/* 231 */         String xml = (new RequestMessage()).CZ615(adf2.getEzd001());
/* 232 */         ResponseMessage rms = new ResponseMessage();
/* 233 */         rms.setXml(xml);
/* 234 */         String ezd404 = rms.fromXmlByPayr();
/* 235 */         if (ezd404 == null || ezd404 == "") {
/* 236 */           throw new AppException("鏁版嵁浼犺緭閿欒!");
/*     */         }
/* 238 */         adf2.setEzd404(ezd404);
/* 239 */         session.update(adf2);
/*     */       }
/*     */     
/* 242 */     } catch (SQLException e) {
/* 243 */       throw new AppException("缂磋垂鏍稿畾澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 246 */         if (proc != null)
/* 247 */           proc.close(); 
/* 248 */       } catch (SQLException ex) {
/* 249 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\CooperativeMedFundCalcBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
