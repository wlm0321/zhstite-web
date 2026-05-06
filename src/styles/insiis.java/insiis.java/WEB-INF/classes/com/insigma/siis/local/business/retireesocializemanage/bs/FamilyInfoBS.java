/*     */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If02;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If04;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.familyinfo.FamilyInfoDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.familyinfo.If02InfoDto;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FamilyInfoBS
/*     */   extends BSSupport
/*     */ {
/*     */   public boolean checkSocialize(Long aac001) throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001");
/*  32 */     queryIf01.setLong("aac001", aac001.longValue());
/*  33 */     List<If01> if01List = queryIf01.list();
/*  34 */     if (if01List.size() == 1) {
/*  35 */       return true;
/*     */     }
/*  37 */     throw new AppException("鑾峰彇璇ヤ汉鍛樼殑绀句細鍖栫鐞嗕俊鎭湁璇?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveIf02(FamilyInfoDto dto) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/*  48 */     List<Long> listAac001_2 = new ArrayList<Long>();
/*  49 */     SysCal syscal = new SysCal();
/*  50 */     Long aaz308 = null;
/*  51 */     for (int i = 0; i < dto.getLists().size(); i++) {
/*  52 */       if ("1".equals(((If02InfoDto)dto.getLists().get(i)).getSign())) {
/*     */         
/*  54 */         If02 if02 = new If02();
/*  55 */         CopyIgnoreProperty.copy(dto.getLists().get(i), if02);
/*  56 */         if02.setAae036(HBUtil.getSysdate());
/*     */         
/*  58 */         aaz308 = null;
/*     */         try {
/*  60 */           aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF02");
/*  61 */         } catch (Exception exception) {}
/*     */ 
/*     */         
/*  64 */         if02.setAaz308(aaz308);
/*  65 */         sess.save(if02);
/*     */       } 
/*     */       
/*  68 */       if ("2".equals(((If02InfoDto)dto.getLists().get(i)).getSign())) {
/*  69 */         Query queryIf02 = sess.createQuery("from If02 where aac001=:aac001 and aac001_2=:aac001_2");
/*  70 */         queryIf02.setLong("aac001", dto.getAac001().longValue());
/*  71 */         queryIf02.setLong("aac001_2", ((If02InfoDto)dto.getLists().get(i)).getAac001_2().longValue());
/*  72 */         List<If02> if02List = queryIf02.list();
/*  73 */         If02 if02 = new If02();
/*  74 */         if (if02List.size() > 0) {
/*  75 */           if02 = if02List.get(0);
/*     */         }
/*     */ 
/*     */         
/*  79 */         If02 if02new = new If02();
/*  80 */         CopyIgnoreProperty.copy(dto.getLists().get(i), if02new);
/*  81 */         List<ArchivesAlterDetailDTO> list = null;
/*  82 */         aaz308 = null;
/*     */         try {
/*  84 */           aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF02");
/*  85 */         } catch (Exception exception) {}
/*     */ 
/*     */         
/*  88 */         if02new.setAaz308(aaz308);
/*  89 */         list = ArchivesAlterBS.propertyCompare(if02, if02new, "IF02");
/*  90 */         for (int j = 0; j < list.size(); j++) {
/*  91 */           If04 if04 = new If04();
/*  92 */           aaz308 = null;
/*     */           try {
/*  94 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF04");
/*  95 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/*  98 */           if04.setAaz308(aaz308);
/*  99 */           if04.setAac001(dto.getAac001());
/* 100 */           if04.setAac001_2(((If02InfoDto)dto.getLists().get(i)).getAac001_2());
/* 101 */           if04.setAae002(syscal.getOpym());
/* 102 */           if04.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 103 */           if04.setAae036(HBUtil.getSysdate());
/*     */           
/* 105 */           if04.setEae001(((ArchivesAlterDetailDTO)list.get(j)).getEae001());
/* 106 */           if04.setAae122(((ArchivesAlterDetailDTO)list.get(j)).getEae015());
/* 107 */           if04.setAae123(((ArchivesAlterDetailDTO)list.get(j)).getEae017());
/* 108 */           if04.setAae124(((ArchivesAlterDetailDTO)list.get(j)).getEae018());
/* 109 */           if04.setAae121(((ArchivesAlterDetailDTO)list.get(j)).getEae016());
/* 110 */           sess.save(if04);
/*     */         } 
/* 112 */         sess.delete(if02);
/* 113 */         sess.save(if02new);
/*     */       } 
/*     */       
/* 116 */       listAac001_2.add(((If02InfoDto)dto.getLists().get(i)).getAac001_2());
/*     */     } 
/*     */ 
/*     */     
/* 120 */     Query queryIf02_2 = sess.createQuery("from If02 where aac001=:aac001 ");
/* 121 */     queryIf02_2.setLong("aac001", dto.getAac001().longValue());
/* 122 */     List<If02> if02List_2 = queryIf02_2.list();
/* 123 */     if (if02List_2.size() > 0)
/* 124 */       for (int k = 0; k < if02List_2.size(); k++) {
/* 125 */         boolean boo = listAac001_2.contains(((If02)if02List_2.get(k)).getAac001_2());
/* 126 */         if (!boo)
/* 127 */           sess.delete(if02List_2.get(k)); 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\FamilyInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
