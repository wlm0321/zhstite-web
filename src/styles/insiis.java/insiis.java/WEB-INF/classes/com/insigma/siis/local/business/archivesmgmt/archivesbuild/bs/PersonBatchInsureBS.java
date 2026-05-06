/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac34;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class PersonBatchInsureBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static void operationPersonInsuRegEvent(InsureDTO insureDto, ArchiveregDTO regDto, HBSession sess) throws AppException {
/*  43 */     Long aac001 = Long.valueOf(regDto.getAac001());
/*  44 */     Query query_ac02 = sess
/*  45 */       .createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140");
/*  46 */     query_ac02.setLong("aac001", aac001.longValue());
/*  47 */     query_ac02.setString("aae140", insureDto.getAae140());
/*  48 */     List<Ac02> ac02Lst = query_ac02.list();
/*  49 */     String aac008 = null;
/*  50 */     for (int i = 0; i < ac02Lst.size(); i++) {
/*  51 */       aac008 = ((Ac02)ac02Lst.get(i)).getAac008();
/*  52 */       if (aac008.equalsIgnoreCase("1")) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  60 */     if (insureDto.getAae140().equalsIgnoreCase("10") || 
/*  61 */       insureDto.getAae140().equalsIgnoreCase("11")) {
/*  62 */       Query query_ac02_1 = sess
/*  63 */         .createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1'");
/*  64 */       query_ac02_1.setLong("aac001", aac001.longValue());
/*  65 */       List<Ac02> ac02Lst_1 = query_ac02_1.list();
/*  66 */       Query query_ac02_2 = sess
/*  67 */         .createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in ('25','26','30')");
/*  68 */       query_ac02_2.setLong("aac001", aac001.longValue());
/*  69 */       List<Ac02> ac02Lst_2 = query_ac02_2.list();
/*     */       
/*  71 */       if (ac02Lst_1.size() == ac02Lst_2.size() && ac02Lst_2.size() != 0) {
/*  72 */         Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  73 */         if (ac01 != null && ac01.getAac001() != null) {
/*  74 */           ac01.setAac007(DateUtil.strDateToNum(regDto.getAae035()));
/*  75 */           sess.update(ac01);
/*     */         } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void operationPersonPropertyRegEvent(ArchiveregDTO regDto, HBSession sess) throws AppException {
/* 174 */     Long aac001 = Long.valueOf(regDto.getAac001());
/* 175 */     Query query = sess.createQuery("from Ac10 a where a.aac001=:aac001");
/* 176 */     query.setLong("aac001", aac001.longValue());
/* 177 */     List<Ac10> ac10Lst = query.list();
/* 178 */     for (int i = 0; i < ac10Lst.size(); i++) {
/* 179 */       Ac10 ac10 = ac10Lst.get(i);
/* 180 */       if (!ac10.getAac155().equalsIgnoreCase("EAC101") && !ac10.getAac155().equalsIgnoreCase("EAC113"))
/*     */       {
/*     */         
/* 183 */         sess.delete(ac10); } 
/*     */     } 
/* 185 */     sess.flush();
/* 186 */     String[] key = { "AAC019", "EAC076", "EAC065", "AAA152", "AAC022", "EAC075", "EAC078", "EAC077", "AAA179", "EAC114", "AKC021", "AAC013" };
/* 187 */     String[] value = { "0", "00", "0", "00", "0", "0", "0", "0", "2", regDto.getAac001(), regDto.getAkc021(), regDto.getAac013() };
/* 188 */     for (int j = 0; j < key.length; j++) {
/* 189 */       Ac10 ac10 = new Ac10();
/* 190 */       Long aaz305 = Long.valueOf(HBUtil.getSequence("SQ_AAZ305"));
/* 191 */       ac10.setAac001(aac001);
/* 192 */       ac10.setAac155(key[j]);
/* 193 */       ac10.setAac156(value[j]);
/* 194 */       ac10.setAaz305(aaz305);
/* 195 */       sess.save(ac10);
/*     */     } 
/* 197 */     Ac34 ac34 = new Ac34();
/* 198 */     Long aaz222 = Long.valueOf(HBUtil.getSequence("SQ_AAZ222"));
/* 199 */     ac34.setAaa154("000");
/* 200 */     ac34.setAac001(aac001);
/* 201 */     ac34.setAac054("190001");
/* 202 */     ac34.setAaz222(aaz222);
/* 203 */     sess.save(ac34);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonBatchInsureBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
