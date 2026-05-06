/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JBInsureAddDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class JBInsureAddBS
/*     */ {
/*     */   public Object save(JBInsureAddDTO dto) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  42 */     SysCal syscal = new SysCal();
/*  43 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  44 */     eventDto.setAaz002(dto.getAaz002());
/*     */     
/*  46 */     List<AB02DTO> list3Lst = dto.getList3List();
/*     */     
/*  48 */     for (int i = 0; i < list3Lst.size(); i++) {
/*     */       
/*  50 */       eventDto.setAaz309("AC21");
/*  51 */       Long aaz308 = null;
/*     */       try {
/*  53 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  54 */       } catch (Exception e) {
/*  55 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  57 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  58 */       Ac21 ac21 = new Ac21();
/*  59 */       ac21.setAaz159(aaz159);
/*  60 */       ac21.setAaz308(aaz308);
/*  61 */       ac21.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  62 */       ac21.setAac001(dto.getAac001());
/*  63 */       ac21.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  64 */       ac21.setAac050(dto.getAac050());
/*  65 */       ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  66 */       ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  67 */       ac21.setAic001(Long.valueOf(0L));
/*  68 */       ac21.setAac033(Long.valueOf(Long.valueOf(dto.getAae035().longValue()).longValue() * 100L + 1L));
/*  69 */       ac21.setEac086(((AB02DTO)list3Lst.get(i)).getEac086());
/*  70 */       ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  71 */       ac21.setAae036(HBUtil.getSysdate());
/*  72 */       ac21.setAae011(name);
/*  73 */       ac21.setAae002(syscal.getOpym());
/*  74 */       if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  75 */         throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */       }
/*  77 */       sess.save(ac21);
/*     */ 
/*     */       
/*  80 */       eventDto.setAaz309("AC22");
/*  81 */       Long aaz308_ac22 = null;
/*     */       try {
/*  83 */         aaz308_ac22 = 
/*  84 */           BusinessLogBS.initializeBusEvent(eventDto);
/*  85 */       } catch (Exception e) {
/*  86 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  88 */       Ac22 ac22 = new Ac22();
/*  89 */       ac22.setAaz308(aaz308_ac22);
/*  90 */       ac22.setAaz159(aaz159);
/*  91 */       ac22.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  92 */       ac22.setAaz001(dto.getAaz001_1());
/*  93 */       ac22.setAac001(dto.getAac001());
/*  94 */       ac22.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  95 */       ac22.setEzd001(((AB02DTO)list3Lst.get(i)).getEzd001());
/*  96 */       ac22.setEac066(dto.getEac066_1());
/*  97 */       ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  98 */       ac22.setAac050(dto.getAac050());
/*  99 */       ac22.setAaz289(Long.valueOf(((AB02DTO)list3Lst.get(i)).getAaz289()));
/* 100 */       ac22.setAab033(((AB02DTO)list3Lst.get(i)).getAab033());
/* 101 */       ac22.setAic020(((AB02DTO)list3Lst.get(i)).getAic020());
/* 102 */       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 103 */       ac22.setAae036(HBUtil.getSysdate());
/* 104 */       ac22.setAae011(name);
/* 105 */       ac22.setAac013(dto.getAac013());
/* 106 */       ac22.setAae002(syscal.getOpym());
/* 107 */       ac22.setEaz132("1");
/* 108 */       sess.save(ac22);
/*     */     } 
/*     */ 
/*     */     
/* 112 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 117 */     HBSession session = HBUtil.getHBSession();
/* 118 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 119 */     query.setLong("aaz002", aaz002.longValue());
/* 120 */     List<Aa50> listAa50 = query.list();
/* 121 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 122 */     List<Ac20> list_ac20 = new ArrayList<Ac20>();
/*     */     
/* 124 */     if (listAa50.size() <= 0) {
/* 125 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 127 */     for (int i = 0; i < listAa50.size(); i++) {
/* 128 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 130 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 131 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 132 */         Ac02 ac02 = new Ac02();
/* 133 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 134 */         ac02.setEaz132("1");
/* 135 */         ac02.setEac070("0");
/* 136 */         ac02.setAac008("1");
/*     */         
/* 138 */         session.save(ac02);
/*     */       }
/* 140 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 141 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 142 */         Ac20 ac20 = new Ac20();
/* 143 */         CopyEventBeanExtends.copy(ac22, ac20);
/*     */         
/* 145 */         ac20.setEaz132("1");
/* 146 */         ac20.setAac031("3");
/* 147 */         session.save(ac20);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\JBInsureAddBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
