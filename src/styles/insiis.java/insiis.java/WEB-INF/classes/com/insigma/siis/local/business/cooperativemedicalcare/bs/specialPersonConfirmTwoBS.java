/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acp2;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirmTwo.returnDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialPersonConfirmTwo.specialPersonConfirmTwoDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class specialPersonConfirmTwoBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<returnDTO> getReturnInfo(String eac130, String eac131, String eac177, String eac181) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     List<returnDTO> lists = new ArrayList<returnDTO>();
/*     */     
/*  39 */     String sql = " select b.eac130,b.eac131,a.eac001,a.aac003,a.aae135,c.eac133,c.eac1332,c.eac134,c.eac1342,c.eac135,c.eac1352,c.eac166,c.eac1662,a.aac001 from ac01 a,acn2 b,acp2 c where a.aac001=b.aac001 and b.aac001=c.aac001 and c.aae100='1'  and c.eac182='1'  and a.aac001 not in (select bbb.aac001 from acp2 bbb where a.aac001=bbb.aac001 and bbb.eac177='" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  45 */       eac177 + "' and bbb.aae100='1' and bbb.eac182='2' and bbb.eac181='" + eac181 + "')";
/*  46 */     if (eac130 != null && !eac130.equals("")) {
/*  47 */       sql = String.valueOf(sql) + " and b.eac130=" + eac130;
/*     */     }
/*  49 */     if (eac131 != null && !eac131.equals("")) {
/*  50 */       sql = String.valueOf(sql) + " and b.eac131=" + eac131;
/*     */     }
/*  52 */     if (eac177 != null && !eac177.equals("")) {
/*  53 */       sql = String.valueOf(sql) + " and c.eac177=" + eac177;
/*     */     }
/*  55 */     if (eac181 != null && !eac181.equals("")) {
/*  56 */       sql = String.valueOf(sql) + " and c.eac181=" + eac181;
/*     */     }
/*     */     
/*  59 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  60 */     Iterator<?> iterator = sQLQuery.list().iterator();
/*  61 */     while (iterator.hasNext()) {
/*  62 */       Object[] tmp = (Object[])iterator.next();
/*  63 */       returnDTO dto = new returnDTO();
/*  64 */       if (tmp[0] != null) {
/*  65 */         dto.setEac130(tmp[0].toString());
/*     */       } else {
/*  67 */         dto.setEac130("");
/*     */       } 
/*  69 */       if (tmp[1] != null) {
/*  70 */         dto.setEac131(tmp[1].toString());
/*     */       } else {
/*  72 */         dto.setEac131("");
/*     */       } 
/*  74 */       if (tmp[2] != null) {
/*  75 */         dto.setEac001(tmp[2].toString());
/*     */       } else {
/*  77 */         dto.setEac001("");
/*     */       } 
/*  79 */       if (tmp[3] != null) {
/*  80 */         dto.setAac003(tmp[3].toString());
/*     */       } else {
/*  82 */         dto.setAac003("");
/*     */       } 
/*  84 */       if (tmp[4] != null) {
/*  85 */         dto.setAae135(tmp[4].toString());
/*     */       } else {
/*  87 */         dto.setAae135("");
/*     */       } 
/*  89 */       if (tmp[5] != null) {
/*  90 */         dto.setEac133(tmp[5].toString());
/*     */       } else {
/*  92 */         dto.setEac133("");
/*     */       } 
/*  94 */       if (tmp[6] != null) {
/*  95 */         dto.setEac1332(tmp[6].toString());
/*     */       } else {
/*  97 */         dto.setEac1332("");
/*     */       } 
/*  99 */       if (tmp[7] != null) {
/* 100 */         dto.setEac134(tmp[7].toString());
/*     */       } else {
/* 102 */         dto.setEac134("");
/*     */       } 
/* 104 */       if (tmp[8] != null) {
/* 105 */         dto.setEac1342(tmp[8].toString());
/*     */       } else {
/* 107 */         dto.setEac1342("");
/*     */       } 
/* 109 */       if (tmp[9] != null) {
/* 110 */         dto.setEac135(tmp[9].toString());
/*     */       } else {
/* 112 */         dto.setEac135("");
/*     */       } 
/* 114 */       if (tmp[10] != null) {
/* 115 */         dto.setEac1352(tmp[10].toString());
/*     */       } else {
/* 117 */         dto.setEac1352("");
/*     */       } 
/* 119 */       if (tmp[11] != null) {
/* 120 */         dto.setEac166(tmp[11].toString());
/*     */       } else {
/* 122 */         dto.setEac166("");
/*     */       } 
/* 124 */       if (tmp[12] != null) {
/* 125 */         dto.setEac1662(tmp[12].toString());
/*     */       } else {
/* 127 */         dto.setEac1662("");
/*     */       } 
/* 129 */       if (tmp[13] != null) {
/* 130 */         dto.setAac001(Long.valueOf(tmp[13].toString()));
/*     */       } else {
/* 132 */         dto.setAac001(Long.valueOf("0"));
/*     */       } 
/* 134 */       lists.add(dto);
/*     */     } 
/*     */     
/* 137 */     return lists;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save1(specialPersonConfirmTwoDTO dto) throws AppException {
/* 142 */     HBSession sess = HBUtil.getHBSession();
/* 143 */     for (int i = 0; i < dto.getLists().size(); i++) {
/* 144 */       Query queryAcp2 = sess.createQuery("from Acp2 where aae100='1' and aac001=:aac001 and eac181=:eac181 and eac182='1'");
/* 145 */       queryAcp2.setLong("aac001", ((returnDTO)dto.getLists().get(i)).getAac001().longValue());
/* 146 */       queryAcp2.setString("eac181", dto.getEac181());
/* 147 */       List<Acp2> acp2List = queryAcp2.list();
/* 148 */       if (acp2List.size() > 0) {
/* 149 */         Acp2 acp2 = acp2List.get(0);
/* 150 */         Query queryAcn3 = sess.createQuery("from Acn3 where aaz308=:aaz308");
/* 151 */         queryAcn3.setLong("aaz308", acp2.getAaz308().longValue());
/* 152 */         List<Acn3> acn3List = queryAcn3.list();
/* 153 */         if (acn3List.size() > 0) {
/* 154 */           Acn3 acn3 = acn3List.get(0);
/*     */           
/* 156 */           Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 157 */           queryAcn2.setLong("aac001", acp2.getAac001().longValue());
/* 158 */           List<Acn2> acn2List = queryAcn2.list();
/* 159 */           if (acn2List.size() > 0) {
/* 160 */             Acn2 acn2 = acn2List.get(0);
/* 161 */             BeanUtil.propertyCopy(acn3, acn2);
/* 162 */             sess.update(acn2);
/*     */           } 
/*     */         } 
/*     */         
/* 166 */         acp2.setAae100("0");
/* 167 */         sess.update(acp2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save2(specialPersonConfirmTwoDTO dto) throws AppException {
/* 175 */     HBSession sess = HBUtil.getHBSession();
/* 176 */     for (int i = 0; i < dto.getLists().size(); i++) {
/* 177 */       returnDTO sp = dto.getLists().get(i);
/* 178 */       Query queryAcp2 = sess.createQuery("from Acp2 where aac001=:aac001 and aae100='1' and eac181=:eac181 and eac182='2'");
/* 179 */       queryAcp2.setLong("aac001", sp.getAac001().longValue());
/* 180 */       queryAcp2.setString("eac181", dto.getEac181());
/* 181 */       List<Acp2> acp2List = queryAcp2.list();
/* 182 */       if (acp2List.size() > 0) {
/* 183 */         ((Acp2)acp2List.get(0)).setAae100("0");
/* 184 */         sess.update(acp2List.get(0));
/* 185 */         sess.flush();
/*     */       } 
/* 187 */       Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACP2");
/* 188 */       Query queryAcp2_2 = sess.createQuery("from Acp2 where aac001=:aac001 and aae100='1' and eac181=:eac181 and eac182='1'");
/* 189 */       queryAcp2_2.setLong("aac001", sp.getAac001().longValue());
/* 190 */       queryAcp2_2.setString("eac181", dto.getEac181());
/* 191 */       List<Acp2> acp2_2List = queryAcp2_2.list();
/* 192 */       if (acp2_2List.size() > 0) {
/* 193 */         Acp2 newAcp2 = new Acp2();
/* 194 */         BeanUtil.propertyCopy(acp2_2List.get(0), newAcp2);
/* 195 */         newAcp2.setAae036(HBUtil.getSysdate());
/* 196 */         newAcp2.setAaz308(aaz308);
/* 197 */         newAcp2.setEac182("2");
/* 198 */         sess.save(newAcp2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\specialPersonConfirmTwoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
