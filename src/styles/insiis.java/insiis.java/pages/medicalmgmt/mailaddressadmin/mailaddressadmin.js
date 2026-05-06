
function onSave(){
	
	   document.all.flag.value='1';
  	if(document.all.aae145.value=='51'||document.all.aae145.value=='11'){
		document.all.eke100.value="";
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('eaz050')== '2'){//判断是否存在自定义银行
	  	       isCheck = true;
	  	    }
	  	}
  		if(isCheck){
	  		alert('已存在自定义银行，请先删除原有的银行账号，再进行新增');
	  		return false;
  		}
  	}
	saveInfo();
}
function onDel(){
	if(document.all.eaz005.value=="1"){
		alert("绑定账户不能删除");
		return;
	}
	document.all.flag.value='2';
	var eke100=document.all.eke100.value;
	if(eke100==""||eke100==null){
		alert("请双击要删除的信息，再点击删除按钮");
		return false;
	}
	saveInfo();
}
function saveInfo(){
	if(document.all.eaz050.value=='1'){
		alert("绑定银行不能在此处操作");
		clear();
		return false;
	}
	if(document.all.aae1451.value!=null&&document.all.aae1451.value!=""){
		if(document.all.aae145.value!=document.all.aae1451.value){
	 		alert("修改时发放方式不能修改！");
	 		return;
	 	}
	}
	if(document.all.aac001.value=='null'){
		alert("请先选择人员");
	 	return;
	}
	if(document.all.aae145.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
	 	alert("请选择支付方式");
	 	return;
	}
	if(document.all.aae145.value=='12'){
		document.all.aae010.value ="";
		document.all.eaz049.value ="";
		document.all.aae009.value ="";
		if(document.all.eac014.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
			alert("请先输入收款人姓名    ");
	 	 	return;  	
		}
	 	if(document.all.eac015.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
	 		alert(" 请先输入收款人地址    "); 	
	 	 	return;  	
	 	}
	 	if(document.all.eac016.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
	 		alert("请先输入收款人邮政编码");  
	 	 	return;  	 	
	 	}
	}
	if(document.all.aae145.value=='11'||document.all.aae145.value=='51'){
		document.all.eac014.value="";  
		document.all.eac015.value="";  
		document.all.eac016.value="";
		if(document.all.aae010.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
	 		alert(" 请先输入银行帐号    ");   
	 	 	return;  	
	 	}
	 	var eaz049=document.all.eaz049.value.replace(/(^\s*)|(\s*$)/g, "");
	 	var aae008=document.all.aae008.value;
	 	if(eaz049.length<1&&aae008.length<1){
	 		alert(" 请先输入开户银行名称");    
			return;  	 	
	 	}                       
	  	if(document.all.aae009.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
	 	 	alert(" 请先输入银行账户户名");     
			return;  	 	
		} 
	}
	odin.submit(document.all.MailAddressAdminForm,doSaveSuccess,null);	
}
function doSaveSuccess (response){
	alert("操作成功");
	var aac001=document.all.aac001.value;
	var aae100=document.all.aae100.value;
	var aae145=document.all.aae145.value;
	var dto={};
		dto.eaz049=document.all.eaz049.value;
		dto.eke100=document.all.eke100.value;
		dto.aae009=document.all.aae009.value;
		dto.aae010=document.all.aae010.value;
		dto.eac014=document.all.eac014.value;
		dto.eac015=document.all.eac015.value;
		dto.eac016=document.all.eac016.value;
	window.returnValue=dto;
	odin.formClear(document.all.MailAddressAdminForm);
	document.all.aac001.value=aac001;
	odin.setSelectValue('aae145',aae145);
	odin.setSelectValue('aae100','1');
	odin.setSelectValue('eaz050','2');
	query();
}
function checkRetrieAdminAudit(response){
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.aac001.value=response.aac001;
	document.all.aac003.value=response.aac003;
	query();
}
function query(){
	var sql="select eke100,aac001,eaz050,aae145,eae020,akc021,aae008,aae010,aae061,aae011,aae036," +
			" decode(aae008,null,eaz049,(select eaz073 from ab52 where aae008=k.aae008)) eaz049," +
			" aae009,eac014,eac015,eac016 " +
			" from Kc54 k where aac001= "+document.all.aac001.value  ;
	var aae100=document.all.aae100.value;
	if(aae100!=""&&aae100!=null){
		sql += " and aae100='"+aae100+"'";
	}
	var params = {};
		params.querySQL = sql;
		params.sqlType = "sql";
	odin.loadPageGridWithQueryParams('grid1',params);
	window.returnValue=null;
}

function aae145Change(){
	if(document.all.aae145.value=='11'||document.all.aae145.value=='51'){
   		document.getElementById("aaa").style.display="";
		document.getElementById("bbb").style.display="none"; 
   	}
   	if(document.all.aae145.value=='12'){
   		document.getElementById("aaa").style.display="none";
		document.getElementById("bbb").style.display=""; 	
   	}
	if(document.all.aae145.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
   		document.getElementById("aaa").style.display="none";
		document.getElementById("bbb").style.display="none"; 	
   	}
} 
   
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	
	odin.setSelectValue("aae145",ds.itemAt(rowIndex).get("aae145"));
	document.all.aae1451.value=ds.itemAt(rowIndex).get("aae145");
 	document.all.eke100.value=ds.itemAt(rowIndex).get("eke100");
 	
	if(ds.itemAt(rowIndex).get("aae145")=='12'){
		document.getElementById("aaa").style.display="none";
		document.getElementById("bbb").style.display=""; 	
	}
	if(ds.itemAt(rowIndex).get("aae145")=='11'||ds.itemAt(rowIndex).get("aae145")=='51'){
		document.getElementById("aaa").style.display="";
		document.getElementById("bbb").style.display="none"; 	
	} 
	if(ds.itemAt(rowIndex).get("eke100")!= null ){
  		document.all.eke100.value =ds.itemAt(rowIndex).get("eke100");
 	} 
	if(ds.itemAt(rowIndex).get("aae010")!= null ){
  		document.all.aae010.value =ds.itemAt(rowIndex).get("aae010");
 	} 
 	if(ds.itemAt(rowIndex).get("eaz049")!= null ){
  		document.all.eaz049.value =ds.itemAt(rowIndex).get("eaz049");
 	} 
 	if(ds.itemAt(rowIndex).get("aae009")!= null ){
  		document.all.aae009.value =ds.itemAt(rowIndex).get("aae009");
 	} 
 	if(ds.itemAt(rowIndex).get("eac014")!= null ){
  		document.all.eac014.value =ds.itemAt(rowIndex).get("eac014");
	} 
	if(ds.itemAt(rowIndex).get("eac015")!= null ){
  		document.all.eac015.value =ds.itemAt(rowIndex).get("eac015");
	} 
	if(ds.itemAt(rowIndex).get("eac016")!= null ){
  		document.all.eac016.value =ds.itemAt(rowIndex).get("eac016");
 	}
	if(ds.itemAt(rowIndex).get("eaz050")!= null ){
  		odin.setSelectValue('eaz050',ds.itemAt(rowIndex).get("eaz050"));
  		document.all.eaz005.value = ds.itemAt(rowIndex).get("eaz050");
 	}
	if(ds.itemAt(rowIndex).get("aae008")!= null ){
  		odin.setSelectValue('aae008',ds.itemAt(rowIndex).get("aae008"));
 	}
 	if(ds.itemAt(rowIndex).get("aae061")!= null ){
  		odin.setSelectValue('aae061',ds.itemAt(rowIndex).get("aae061"));
 	}
 	
	var dto={};
	  
		dto.eaz049=document.all.eaz049.value;
		dto.eke100=document.all.eke100.value;
		dto.aae009=document.all.aae009.value;
		dto.aae010=document.all.aae010.value;
		dto.eac014=document.all.eac014.value;
		dto.eac015=document.all.eac015.value;
		dto.eac016=document.all.eac016.value;
   window.returnValue=dto;
   if(document.all.eaz050.value=='1'){
	odin.ext.getCmp('eaz049').disable();
	odin.setComboReadOnly('aae145',true);
	odin.setComboReadOnly('aae100',true);
	odin.setComboReadOnly('aae008',true);
	odin.ext.getCmp('aae009').disable();
    odin.ext.getCmp('aae010').disable();
	}else{
	odin.ext.getCmp('eaz049').enable();
	odin.setComboReadOnly('aae145',false);
	odin.setComboReadOnly('aae100',false);
	odin.setComboReadOnly('aae008',false);
	odin.ext.getCmp('aae009').enable();
    odin.ext.getCmp('aae010').enable();
	}
}
function clear(){
	odin.setSelectValue('aae145','51');
	odin.setSelectValue('eaz050','2');
	document.all.eaz049.value='';
	document.all.aae009.value='';
	document.all.aae010.value='';
}

function onUpdate(){
	document.all.flag.value='3';
	if(document.all.eaz005.value!=document.all.eaz050.value){
		alert("绑定和自定义账户不能相互修改");
	}else{
		if(document.all.eke100.value!=null && document.all.eke100.value!=""){
		odin.submit(document.all.MailAddressAdminForm,doSaveSuccess,null);	
	}else{
		alert("未选择账户，不能修改");
	}
	}
	
	

}
function shuxing(){
	if(document.all.eaz050.value=='1'){
	odin.ext.getCmp('eaz049').disable();
	odin.setComboReadOnly('aae145',true);
	odin.setComboReadOnly('aae100',true);
	odin.setComboReadOnly('aae008',true);
	odin.ext.getCmp('aae009').disable();
    odin.ext.getCmp('aae010').disable();
    query();

	}else{
	odin.ext.getCmp('eaz049').enable();
	odin.setComboReadOnly('aae145',false);
	odin.setComboReadOnly('aae100',false);
	odin.setComboReadOnly('aae008',false);
	odin.ext.getCmp('aae009').enable();
    odin.ext.getCmp('aae010').enable();
    query();
	}
}




