/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.keyinfoalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditCheckTimeBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KeyInfoAlterFirstAuditVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ArchiveQueryDTO getPersonChangedInfoByAac001(Long aac001) throws AppException {
/* 20 */     PersonPublicBS bs = new PersonPublicBS();
/* 21 */     if (AuditingBS.checkPersonAuditIsDoneFirstOrNot(aac001).booleanValue()) {
/* 22 */       if (!AuditingBS.checkPersonAuditingIsDoneOrNot(aac001, "ac30", "A20010").booleanValue()) {
/* 23 */         throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囦汉鍛樺叧閿俊鎭慨鏀癸紝浣嗘湭鍋氫簩瀹″鏍革紝璇峰幓浜屽瀹℃牳绐楀彛锛?);
/*    */       }
/* 25 */       throw new AppException("璇ヤ汉鍛樻病鏈変竴瀹′笟鍔?);
/*    */     } 
/*    */     
/* 28 */     return bs.getPersonInfoChangedInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void firstauditsave(PersonInfoDTO dto) throws AppException {
/* 34 */     AuditCheckTimeBS auditbs = new AuditCheckTimeBS();
/* 35 */     auditbs.firstauditsave(dto.getAac001());
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\keyinfoalter\KeyInfoAlterFirstAuditVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
