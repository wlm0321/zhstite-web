/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Abe7;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Abe7Id;
/*     */ import com.insigma.siis.local.module.fundcollection.complementarymedicine.Abe7Dto;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ComplementaryMedicineBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Double getEaa023(Long aae002) throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     Query queryAa02 = sess.createQuery("from Aa02 where eaa021 <=:aae002 and eaa022 = '95' order by eaa021 desc");
/*  32 */     queryAa02.setLong("aae002", aae002.longValue());
/*  33 */     List<Aa02> aa02List = queryAa02.list();
/*  34 */     Long aae002_2 = Long.valueOf(0L);
/*  35 */     if (aa02List.size() > 0) {
/*  36 */       aae002_2 = ((Aa02)aa02List.get(0)).getEaa021();
/*     */     }
/*     */     
/*  39 */     Query queryAa02_2 = sess.createQuery("from Aa02 where eaa022 = '95' and eaa021 =:aae002");
/*  40 */     queryAa02_2.setLong("aae002", aae002_2.longValue());
/*  41 */     List<Aa02> aa02List_2 = queryAa02_2.list();
/*  42 */     if (aa02List_2.size() > 0) {
/*  43 */       return Double.valueOf(((Aa02)aa02List_2.get(0)).getEaa023().doubleValue() * 0.002D);
/*     */     }
/*  45 */     return Double.valueOf(0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void createAbe7Info(Long aae002) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*     */     try {
/*  56 */       CallableStatement proc = sess.connection().prepareCall(
/*  57 */           "{call sbp_denizenmedicaremgmt.p_Shengchengbujiao(?,?,?)}");
/*  58 */       proc.setLong(1, aae002.longValue());
/*  59 */       proc.registerOutParameter(2, 4);
/*  60 */       proc.registerOutParameter(3, 12);
/*  61 */       proc.execute();
/*  62 */       int return_ret = proc.getInt(2);
/*  63 */       String return_msg = proc.getString(3);
/*  64 */       proc.close();
/*  65 */       if (return_ret == -1) {
/*  66 */         throw new AppException(return_msg);
/*     */       }
/*  68 */     } catch (Exception e) {
/*  69 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAbe7(Long aae002) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     Query queryAbe7 = sess.createQuery("from Abe7 where aae002=:aae002");
/*  82 */     queryAbe7.setLong("aae002", aae002.longValue());
/*  83 */     List<Abe7> abe7List = queryAbe7.list();
/*  84 */     if (abe7List.size() > 0) {
/*  85 */       return true;
/*     */     }
/*  87 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Abe7Dto> queryAbe7(Long aae002) throws AppException {
/*  92 */     List<Abe7Dto> list = new ArrayList<Abe7Dto>();
/*  93 */     HBSession sess = HBUtil.getHBSession();
/*  94 */     SQLQuery sQLQuery = sess.createSQLQuery("select eab014,aae002,aab119,aic020,aae058,aae024,aae020 from Abe7 where aae002=:aae002");
/*  95 */     sQLQuery.setLong("aae002", aae002.longValue());
/*  96 */     List<Object[]> abe7List = sQLQuery.list();
/*  97 */     if (abe7List.size() > 0) {
/*  98 */       for (int i = 0; i < abe7List.size(); i++) {
/*  99 */         Object[] obj = abe7List.get(i);
/* 100 */         Abe7Dto dto = new Abe7Dto();
/* 101 */         dto.setEab014(obj[0].toString());
/* 102 */         dto.setAae002(Long.valueOf(obj[1].toString()));
/* 103 */         dto.setAab119(Long.valueOf(obj[2].toString()));
/* 104 */         dto.setAic020(Double.valueOf(obj[3].toString()).doubleValue());
/* 105 */         dto.setAae058(Double.valueOf(obj[4].toString()).doubleValue());
/* 106 */         dto.setAae024(Double.valueOf(obj[5].toString()).doubleValue());
/* 107 */         dto.setAae020(Double.valueOf(obj[6].toString()).doubleValue());
/* 108 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 111 */       throw new AppException("璇ヤ笟鍔℃湡杩樻病鏈夌粨绠?);
/*     */     } 
/* 113 */     return list;
/*     */   }
/*     */   
/*     */   public void save(List<Abe7Dto> lists) throws AppException {
/* 117 */     HBSession sess = HBUtil.getHBSession();
/* 118 */     boolean temp = false;
/* 119 */     for (int i = 0; i < lists.size(); i++) {
/* 120 */       if (((Abe7Dto)lists.get(i)).getEab014() != null && !"".equals(((Abe7Dto)lists.get(i)).getEab014())) {
/* 121 */         if ("5".equals(((Abe7Dto)lists.get(i)).getEab014())) {
/* 122 */           temp = true;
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
/* 149 */           Abe7Dto dto = new Abe7Dto();
/* 150 */           CopyIgnoreProperty.copy(lists.get(i), dto);
/*     */           
/* 152 */           if (Double.valueOf(dto.getAab119().longValue()).doubleValue() * Double.valueOf(dto.getAic020()).doubleValue() - Double.valueOf(dto.getAae058()).doubleValue() > 1.0D || Double.valueOf(dto.getAab119().longValue()).doubleValue() * Double.valueOf(dto.getAic020()).doubleValue() - Double.valueOf(dto.getAae058()).doubleValue() < -1.0D) {
/* 153 */             throw new AppException("鎶曚繚浜哄憳鍜屾姇淇濇爣鍑嗙殑涔樼Н涓嶇瓑浜庡悎璁?);
/*     */           }
/* 155 */           if (Double.valueOf(dto.getAae058()).doubleValue() - Double.valueOf(dto.getAae024()).doubleValue() - Double.valueOf(dto.getAae020()).doubleValue() > 1.0D || Double.valueOf(dto.getAae058()).doubleValue() - Double.valueOf(dto.getAae024()).doubleValue() - Double.valueOf(dto.getAae020()).doubleValue() < -1.0D) {
/* 156 */             throw new AppException("璐㈡斂璧勯噾涓庡尰鐤楃粺绛瑰熀閲戠殑鍜屼笉绛変簬鍚堣");
/*     */           }
/*     */           
/* 159 */           Query queryAbe7 = sess.createQuery("from Abe7 t where t.id.aae002=:aae002 and t.id.eab014='5'");
/* 160 */           queryAbe7.setLong("aae002", dto.getAae002().longValue());
/* 161 */           List<Abe7> abe7List = queryAbe7.list();
/* 162 */           if (abe7List.size() > 0) {
/* 163 */             ((Abe7)abe7List.get(0)).setAab119(dto.getAab119());
/* 164 */             ((Abe7)abe7List.get(0)).setAic020(Double.valueOf(dto.getAic020()));
/* 165 */             ((Abe7)abe7List.get(0)).setAae058(Double.valueOf(dto.getAae058()));
/* 166 */             ((Abe7)abe7List.get(0)).setAae024(Double.valueOf(dto.getAae024()));
/* 167 */             ((Abe7)abe7List.get(0)).setAae020(Double.valueOf(dto.getAae020()));
/* 168 */             sess.update(abe7List.get(0));
/*     */           } else {
/* 170 */             Abe7 abe7 = new Abe7();
/* 171 */             Abe7Id abe7id = new Abe7Id();
/* 172 */             abe7id.setEab014("5");
/* 173 */             abe7id.setAae002(dto.getAae002());
/*     */             
/* 175 */             abe7.setId(abe7id);
/* 176 */             abe7.setAab119(dto.getAab119());
/* 177 */             abe7.setAic020(Double.valueOf(dto.getAic020()));
/* 178 */             abe7.setAae058(Double.valueOf(dto.getAae058()));
/* 179 */             abe7.setAae024(Double.valueOf(dto.getAae024()));
/* 180 */             abe7.setAae020(Double.valueOf(dto.getAae020()));
/* 181 */             sess.save(abe7);
/*     */           } 
/*     */           
/* 184 */           sess.flush();
/*     */         } 
/*     */       } else {
/*     */         
/* 188 */         throw new AppException("鏁版嵁鏈夎");
/*     */       } 
/*     */     } 
/* 191 */     if (!temp)
/* 192 */       throw new AppException("娌℃湁杈撳叆鐭ラ潚浜哄憳鐨勬暟鎹紝涓嶈兘淇濆瓨"); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\ComplementaryMedicineBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
