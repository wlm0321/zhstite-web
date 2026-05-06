/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.checkinfoinput;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HKC4DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk20;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkinfoinput.CheckInfoInputFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CheckInfoInputBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/*  37 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/*  41 */     this.items = items;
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
/*     */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  53 */     personInfoDTO dto = new personInfoDTO();
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  60 */     Hk20 hk20 = (Hk20)sess.createQuery("from Hk20 a where aac001=" + aac001 + " and hkc053='1' ").uniqueResult();
/*  61 */     if (hk20 == null) {
/*  62 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪浣庢敹鍏ユ牳瀵圭敵璇凤紒");
/*     */     }
/*     */     
/*  65 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where aae100='1' and hkc001=" + hk20.getHkc001()).uniqueResult();
/*  66 */     if (hk01 != null) {
/*  67 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囨牳瀵逛俊鎭綍鍏ワ紒");
/*     */     }
/*     */ 
/*     */     
/*  71 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  72 */     if (ac01 == null) {
/*  73 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  75 */     BeanUtil.propertyCopy(ac01, dto);
/*  76 */     BeanUtil.propertyCopy(hk20, dto);
/*     */ 
/*     */     
/*  79 */     dto.setHkc078(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  80 */     dto.setHkc079(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     return dto;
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
/*     */   public void save(CheckInfoInputFormDTO dto) throws AppException {
/* 101 */     HBSession session = HBUtil.getHBSession();
/* 102 */     dto.setHkc035(DateUtil.dateToString((new SysCal()).getSysdate(), "yyyy-MM-dd"));
/* 103 */     dto.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 104 */     dto.setAae100("1");
/*     */     
/* 106 */     Hk01 hk01 = new Hk01();
/* 107 */     BeanUtil.propertyCopy(dto, hk01);
/* 108 */     session.save(hk01);
/*     */ 
/*     */     
/* 111 */     if (this.items != null && this.items.size() > 0) {
/* 112 */       for (int i = 0; i < this.items.size(); i++) {
/* 113 */         HKC2DTO hkc2dto = this.items.get(i);
/* 114 */         Hk02 hk02 = new Hk02();
/* 115 */         Hk02Id hk02Id = new Hk02Id();
/* 116 */         hk02Id.setAac001(hkc2dto.getAac001());
/* 117 */         hk02Id.setHkc001(Long.valueOf(Long.parseLong(dto.getHkc001())));
/* 118 */         BeanUtil.propertyCopy(hkc2dto, hk02);
/* 119 */         hk02.setId(hk02Id);
/* 120 */         hk02.setHkc035(HBUtil.getSysdate());
/* 121 */         hk02.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */         
/* 123 */         session.save(hk02);
/* 124 */         session.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 129 */     Hk03 hk03 = new Hk03();
/* 130 */     Hk03Id id = new Hk03Id();
/* 131 */     id.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/* 132 */     id.setHkc001(Long.valueOf(Long.parseLong(dto.getHkc001())));
/* 133 */     BeanUtil.propertyCopy(dto, hk03);
/* 134 */     hk03.setId(id);
/* 135 */     session.save(hk03);
/*     */ 
/*     */ 
/*     */     
/* 139 */     Hk09 hk09 = new Hk09();
/* 140 */     BeanUtil.propertyCopy(dto, hk09);
/* 141 */     session.save(hk09);
/*     */ 
/*     */     
/* 144 */     CivilUtil cu = new CivilUtil();
/* 145 */     HK25DTO dto1 = new HK25DTO();
/* 146 */     dto1.setHkc001(Long.valueOf(Long.parseLong(dto.getHkc001())));
/* 147 */     dto1.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/*     */ 
/*     */     
/* 150 */     cu.saveHK25(dto1);
/*     */     
/* 152 */     HKC4DTO hkc4dto = new HKC4DTO();
/* 153 */     BeanUtil.propertyCopy(dto, hkc4dto);
/* 154 */     hkc4dto.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/* 155 */     hkc4dto.setHkc001(Long.valueOf(Long.parseLong(dto.getHkc001())));
/* 156 */     hkc4dto.setHkc184("1");
/* 157 */     hkc4dto.setHkc051("H10003");
/* 158 */     cu.changeHkc4(hkc4dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\checkinfoinput\CheckInfoInputBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
