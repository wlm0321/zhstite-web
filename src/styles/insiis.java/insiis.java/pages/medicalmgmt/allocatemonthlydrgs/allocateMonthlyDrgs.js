var temp=0;//用于当险种是全部是对grid的行控制
var clflag="0";//处理标志
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
var aka018;
//查询
function onQuery(){
	aka018=document.all.aka018.value;
	
	var eke108 = document.all.eke108.value;
	var queryDTO = {};
	queryDTO.ake056_bg = document.all.ake056_bg.value;
	queryDTO.ake056_ed = document.all.ake056_ed.value;
	queryDTO.ekf004 = document.all.ekf004.value;
	queryDTO.aaz107 = document.all.aaz107.value;
	queryDTO.akb022 = document.all.akb0221.value;
	queryDTO.aka018 = document.all.aka018.value; 
	queryDTO.aka028 = document.all.aka028.value;
	queryDTO.eke108 = document.all.eke108.value;
    queryDTO.eke111_bg = document.all.eke111_bg.value;
    queryDTO.eke111_ed = document.all.eke111_ed.value;
    queryDTO.param1 = MDParam.param1;
    queryDTO.aae002 = document.all.aae002.value;
    query(queryDTO,querySuccess,null);
	
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.akb082=(response.data[i]).akb082;//预留比例
		grid1Data[i].data.ekb010=(response.data[i]).ekb010;
		if((response.data[i]).aka018 == ""){
			grid1Data[i].data.aka018 = "0";
		}else{
			grid1Data[i].data.aka018=(response.data[i]).aka018;
		}	
		grid1Data[i].data.aka028=(response.data[i]).aka028;//结算类型
		grid1Data[i].data.aae044=(response.data[i]).aae044;
		grid1Data[i].data.aaz107=(response.data[i]).aaz107;
		grid1Data[i].data.aae008=(response.data[i]).aae008;
		grid1Data[i].data.aae009=(response.data[i]).aae009;
		grid1Data[i].data.aae010=(response.data[i]).aae010;
		grid1Data[i].data.aae030=(response.data[i]).aae030;
		grid1Data[i].data.aae031=(response.data[i]).aae031;
		grid1Data[i].data.akb065=(response.data[i]).akb065;
		grid1Data[i].data.ekb009=(response.data[i]).ekb009;//门诊人数
		grid1Data[i].data.ekb006=(response.data[i]).ekb006;
		grid1Data[i].data.akb068=(response.data[i]).akb068;
		grid1Data[i].data.ekb012=(response.data[i]).ekb012;
		grid1Data[i].data.ekb013=(response.data[i]).ekb013;
		grid1Data[i].data.akb090=(response.data[i]).akb090;
		grid1Data[i].data.ekb001=(response.data[i]).ekb001;
		grid1Data[i].data.ekb002=(response.data[i]).ekb002;
		grid1Data[i].data.ekb005=(response.data[i]).ekb005;
		grid1Data[i].data.ekb004=(response.data[i]).ekb004;
		grid1Data[i].data.ekb003=(response.data[i]).ekb003;
		grid1Data[i].data.akb079=(response.data[i]).akb079;
		grid1Data[i].data.ekb014=(response.data[i]).ekb014;
		grid1Data[i].data.ekb015=(response.data[i]).ekb015;
		grid1Data[i].data.ake046=(response.data[i]).ake046;//共济账户
		grid1Data[i].data.akb069=(response.data[i]).akb069;
		grid1Data[i].data.ekb017 = (response.data[i]).ekb017;
		grid1Data[i].data.akb094 = (response.data[i]).akb094;
		grid1Data[i].data.akc264 = (response.data[i]).akc264;
		grid1Data[i].data.eae020 = (response.data[i]).eae020;		
		grid1Data[i].data.ekb011 = (response.data[i]).ekb011;
		grid1Data[i].data.aaz272 = (response.data[i]).aaz272;
		grid1Data[i].data.ekb020 = (response.data[i]).ekb020;
		grid1Data[i].data.ekb021 = (response.data[i]).ekb021;
		grid1Data[i].data.ekb022 = (response.data[i]).ekb022;
		grid1Data[i].data.ekb023 = (response.data[i]).ekb023;
		grid1Data[i].data.ekb024 = (response.data[i]).ekb024;
		grid1Data[i].data.ekb025 = (response.data[i]).ekb025;
		grid1Data[i].data.ekb026 = (response.data[i]).ekb026;
		grid1Data[i].data.ekb027 = (response.data[i]).ekb027;
		grid1Data[i].data.ekb028 = (response.data[i]).ekb028;
		grid1Data[i].data.ekb029 = (response.data[i]).ekb029;
		grid1Data[i].data.aae013 = (response.data[i]).aae013;
    	grid1Data[i].data.ake056 = (response.data[i]).ake056;
    	grid1Data[i].data.aae011 = (response.data[i]).aae011;
    	
    	grid1Data[i].data.ekb016 = (response.data[i]).ekb016;
    	grid1Data[i].data.ekb034 = (response.data[i]).ekb034;
    	grid1Data[i].data.ekb036 = (response.data[i]).ekb036;
    	grid1Data[i].data.akb070 = (response.data[i]).akb070;
    	grid1Data[i].data.akb071 = (response.data[i]).akb071;
    	grid1Data[i].data.aka078 = (response.data[i]).aka078;
    	
    	grid1Data[i].data.ekb102 = (response.data[i]).ekb102;
    	grid1Data[i].data.ekb103 = (response.data[i]).ekb103;
    	grid1Data[i].data.ekb104 = (response.data[i]).ekb104;
    	grid1Data[i].data.ekb105 = (response.data[i]).ekb105;
    	grid1Data[i].data.ekb106 = (response.data[i]).ekb106;
    	grid1Data[i].data.ekb107 = (response.data[i]).ekb107;
    	grid1Data[i].data.ekb108 = (response.data[i]).ekb108;
    	
    	
    	var eke133;
		if(!(response.data[i]).eke133){
			eke133=0;
		}else{
			eke133=(response.data[i]).eke133;
		}
    	
    	if((response.data[i]).eae020 == "25"){
    		grid1Data[i].data.ekb001 = 0;
    		grid1Data[i].data.ekb001a = (response.data[i]).ekb001+eke133;
    	}else{
    		grid1Data[i].data.ekb001 = (response.data[i]).ekb001;
    		grid1Data[i].data.ekb001a = eke133;
    	}
    	
    	grid1Data[i].data.ekb001b = (response.data[i]).ekb001+eke133;
    	
    	grid1Data[i].data.ekb038 = (response.data[i]).ekb038;
    	grid1Data[i].data.ekb039 = (response.data[i]).ekb039;
    	
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
//生成月结算计划
var icount=0;//记录操作的医疗机构数量
 
//保存前检查
function savecheck(){
	if(aka018!=document.all.aka018.value){
		alert("请根据条件进行查询后再操作");
		return false;
	}
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	icount = 0;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('aka018')=="0"||rs.get('aka018')=="1")){
  	    	icount += 1;
			isCheck = true;
  	    }
  	}
  	if(clflag=='1'){
  		alert("正在处理中请不要重复操作！");
  		return false;
  	}
  	if(isCheck==false){
  		alert("请选择要操作的定点机构");
  		return false;
  	}
  	return true;
}
function onSave(){
	var aae002=document.all.aae002.value;
	if(aae002==""){
		alert("请选择业务年月");
		return false;
	}
	if(savecheck()){
			document.all.operatename.value=icount+"家医疗机构生成月结算数据";
			document.all.type.value='2';//表示生成结算数据
			document.all.aae030.value=document.all.eke111_bg.value.replace(/-/g,"");
			document.all.aae031.value=document.all.eke111_ed.value.replace(/-/g,"");
			clflag='1';
		  	odin.getGridJsonData("grid1");
		  	odin.submit(document.AllocateMonthlyDrgsForm,saveSuccess,failsave);
  	}
}

function saveSuccess(){
	alert("计算成功");
	clflag='0';
	onQuery();
}
function failsave(response){
	clflag='0';
	alert(response.mainMessage+response.detailMessage);
	return false;
}
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){                     
	doTime1(obj);                              
	if(obj.value==""){                         
		return false;                            
	}                                          
	if(obj.value<document.all.eke111_bg.value){   
		alert("开始时间不能大于结束时间！");     
		obj.value="";                            
	}                                          
	                                           
}                                            

function doTime1(obj){                                                                       
	var thisTime = obj.value.replace(/-/g,"");                                                       
	if(thisTime==""){                                                                                
		obj.value="";                                                                                  
	}else{                                                                                               
		document.all.aae002.value =thisTime.substr(0,6);                                              
	}	                                                                                               
}                                                                                                  
                                            
//function doTab(obj){                          
//	if(window.event.keyCode == "0x09"){         
//		doTime(obj);                              
//	}                                           
//}  

function doTime(obj){                                                                                
//	var thisTime = obj.value.replace(/-/g,"");                                          
//	if(thisTime==""){                                                                       
//		obj.value="";                                                                         
//	}else{                                                                                     
		getaae031();                                                                          
//	}	                                                                                      
}                                                                                         
function getaae031(){                                                                                               
	var aae030 = document.all.eke111_bg.value.replace(/-/g,"");                                                
	var aae031 =aae030;                                                                                           
	if(aae030==""){                                                                                               
		aae031="";                                                                                                  
		document.all.aae031.value = aae031;                                                                         
	}else{                                                                                                           
		var month = aae030.substr(4,2);                                                                             
		if(month == "01" || month == "03" || month == "05" || month == "07" || month == "08" || month == "10" || month == "12"){  
			aae031 = aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+31;                                                
		}else if(month == "04" || month == "06" || month == "09" || month == "11" ){                                        
			aae031 = aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+30;                                                
		}else{                                                                                                      
			aae031 = aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+28;                                                
		}                                                                                                       
//		aae031 = getFirstAndLastMonthDay(aae030.substr(0,4),aae030.substr(4,2),DateUtil.FMT_YYYY_MM_DD);            
		document.all.eke111_ed.value =aae031;                                                                          
		document.all.aae002.value =aae030.substr(0,6);                                                              
	}	                                                                                                            
}                                                                                                               

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	document.all.ekb103.value = ds.itemAt(rowIndex).get("ekb103");
	document.all.ekb104.value = ds.itemAt(rowIndex).get("ekb104");
	document.all.ekb105.value = ds.itemAt(rowIndex).get("ekb105");
	document.all.ekb106.value = ds.itemAt(rowIndex).get("ekb106");
	document.all.ekb108.value = ds.itemAt(rowIndex).get("ekb108");
	
	document.all.eke108_1.value = ds.itemAt(rowIndex).get("eae020");
	
	document.all.ekb036.value = ds.itemAt(rowIndex).get("ekb036");
	document.all.ekb034.value = ds.itemAt(rowIndex).get("ekb034");
	document.all.ekb016.value = ds.itemAt(rowIndex).get("ekb016");
	document.all.ekb001.value = ds.itemAt(rowIndex).get("ekb001");
	document.all.ekb001a.value = ds.itemAt(rowIndex).get("ekb001a");
	document.all.ekb001b.value = ds.itemAt(rowIndex).get("ekb001b");
	
	document.all.aka018_1.value = ds.itemAt(rowIndex).get("aka018");
	document.all.aaz272.value = ds.itemAt(rowIndex).get("aaz272");
	document.all.aaz107_1.value = ds.itemAt(rowIndex).get("aaz107");
 	document.all.aae044_1.value = ds.itemAt(rowIndex).get("aae044");
 	document.all.aae030_1.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031_1.value = ds.itemAt(rowIndex).get("aae031");
	document.all.akb065.value = ds.itemAt(rowIndex).get("akb065");
	document.all.ekb009.value = ds.itemAt(rowIndex).get("ekb009");
	document.all.akb079.value = ds.itemAt(rowIndex).get("akb079");
	document.all.ekb014.value = ds.itemAt(rowIndex).get("ekb014");
	document.all.ekb015.value = ds.itemAt(rowIndex).get("ekb015");
	document.all.ake046.value = ds.itemAt(rowIndex).get("ake046");//共济账户
	document.all.akb068.value = ds.itemAt(rowIndex).get("akb068");
	document.all.ekb001.value = ds.itemAt(rowIndex).get("ekb001");
	document.all.ekb002.value = ds.itemAt(rowIndex).get("ekb002");
	document.all.ekb005.value = ds.itemAt(rowIndex).get("ekb005");
 
	document.all.ekb003.value = ds.itemAt(rowIndex).get("ekb003");
	document.all.ekb017.value = ds.itemAt(rowIndex).get("ekb017");
	document.all.ekb004.value = ds.itemAt(rowIndex).get("ekb004");
	document.all.akb094.value = ds.itemAt(rowIndex).get("akb094");
	document.all.akb082.value = ds.itemAt(rowIndex).get("akb082");
	document.all.akb090.value = ds.itemAt(rowIndex).get("akb090");
	document.all.akb0901.value = ds.itemAt(rowIndex).get("akb090");
	document.all.akb069.value = ds.itemAt(rowIndex).get("akb069");
	document.all.akc264.value = ds.itemAt(rowIndex).get("akc264");
	document.all.akc2641.value= ds.itemAt(rowIndex).get("akc264");
	document.all.ekb020.value = ds.itemAt(rowIndex).get("ekb020");
	document.all.ekb028.value = ds.itemAt(rowIndex).get("ekb028");
	document.all.ekb011.value = ds.itemAt(rowIndex).get("ekb011");
	document.all.ekb029.value = ds.itemAt(rowIndex).get("ekb029");
	document.all.ekb027.value = ds.itemAt(rowIndex).get("ekb027");
	document.all.ekb021.value = ds.itemAt(rowIndex).get("ekb021");
	document.all.ekb022.value = ds.itemAt(rowIndex).get("ekb022");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
	document.all.eaz002.value = ds.itemAt(rowIndex).get("eaz002");// 审核状态 为 1 的 表示审核通过
	document.all.akb070.value = ds.itemAt(rowIndex).get("akb070");
	document.all.akb071.value = ds.itemAt(rowIndex).get("akb071");
	document.all.aka078.value = ds.itemAt(rowIndex).get("aka078");
	
	
	var akb094=ds.itemAt(rowIndex).get("akb094");
	var ekb036 = ds.itemAt(rowIndex).get("ekb036");
	var ekb034 = ds.itemAt(rowIndex).get("ekb034");
	var ekb016 = ds.itemAt(rowIndex).get("ekb016");
	var ekb001a = ds.itemAt(rowIndex).get("ekb001a");
	var ekb001b = ds.itemAt(rowIndex).get("ekb001b"); 
	document.all.jbjjx.value=Math.floor((akb094-ekb036-ekb034-ekb016)* 100) / 100;
	document.all.hjzf.value=Math.floor((akb094+ekb001b)* 100) / 100;
	
	document.all.ekb038.value = ds.itemAt(rowIndex).get("ekb038");
	document.all.ekb039.value = ds.itemAt(rowIndex).get("ekb039");
	
//  document.all.ekb020.style.background="#FCFCFC";  		//颜色 
//  document.all.ekb011.style.background="#FCFCFC";  	//颜色
}
function ekb011change(obj){
	var akc2641=document.all.akc2641.value;
	var akb094=document.all.akb094.value;
	var ekb020=document.all.ekb020.value;
	var akb090=document.all.akb090.value;
	var ekb011=document.all.ekb011.value;
	var akb069=document.all.akb069.value;
	if(odin.round(akc2641-ekb020-akb090-ekb011,2)<0){
		alert("请输入正确扣款金额");
		document.all.ekb011.value='0';
	    document.all.akc264.value=odin.round(akb094-ekb020-akb090-ekb011-akb069,2);
		return;
	}
	document.all.akc264.value=odin.round(akb094-ekb020-akb090-ekb011-akb069,2);
}
function doChange(){
	var aae002=document.all.aae002.value;
	if(aae002==""){
		alert("请选择业务年月");
		return false;
	}
	document.all.operatename.value="保存月结算数据";
	var akc2641=document.all.akc2641.value;
	if(document.all.aka018_1.value=="2"||document.all.aka018_1.value=="3"){
 		alert("该记录不可调整");
 		return;
 	}
 	if(document.all.aka018_1.value==""){
 		alert("请先选择记录");
 		return;
 	}
 	if( document.all.aaz272.value==""||document.all.aaz272.value==0){
 		alert("请先选择已月结算纪录进行修改！");
 		return;
 	}
 	var str=document.all.aae013.value;
	var realLength = 0, len = str.length, charCode = -1;
    for (var i = 0; i < len; i++) {
        charCode = str.charCodeAt(i);
        if (charCode >= 0 && charCode <= 128) realLength += 1;
        else realLength += 2;
    }
    if(len>500){
		alert("备注长度不能超过500，输入长度为"+realLength+"！");
		return;
	}
 	var dto={};
	 	dto.aae030=document.all.aae030_1.value;
	 	dto.aae031=document.all.aae031_1.value;
	 	dto.aaz107=document.all.aaz107_1.value;
//	 	dto.eke108=document.all.eke108.value;
		dto.eke108=document.all.eke108_1.value;
		dto.aae002=document.all.aae002.value;
	 	dto.aaz272=document.all.aaz272.value;
	 	dto.akc264=document.all.akc264.value;
	 	dto.akb090=document.all.akb090.value;
	 	dto.aae013=document.all.aae013.value;
     	dto.ekb020=document.all.ekb020.value; //审核扣款
 	 	dto.ekb011=document.all.ekb011.value;// 暂缓拨付
 		dto.ekb029=document.all.ekb029.value;// 支付暂缓拨付款
 		dto.ekb027=document.all.ekb027.value;// 调整金额
 		dto.ekb028=document.all.ekb028.value;// 扣除定金
 		dto.akb071=document.all.akb071.value;//阳光医保审核扣款
 		dto.akb070=document.all.akb070.value;//诚信金扣款
 		dto.aka078=document.all.aka078.value;
 	saveTiaoZhen(dto,succ1,null);
 }
function succ1(){
	alert("保存月结算数据成功");
// 	odin.formClear(document.AllocateMonthlyDrgsForm);
 	onQuery( );
}

function savetoall(){
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('aka018')=="1")){
  	       isCheck = true;
  	    }
  	}
  	isCheck=true;
  	if(isCheck==false){
  	   alert("请选择已结算记录");
  	}else{  
		var gridItemStore=Ext.getCmp("grid1").store;
		var saveData=new Array();
		var j=0;
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
				}
				j++;
			}
		}
		var grid1Data = Ext.util.JSON.encode(saveData);//把数组打包成json
		saveToAll(grid1Data,succ1,null);
	}
}

function ekb020Change(obj){	 
	var akc264;//社保实付
	var	akb094=parseFloat(document.all.akb094.value);// 社保支付
	var	akb069=parseFloat(document.all.akb069.value);// 审核扣款(明细)
	var	akb082=parseFloat(document.all.akb082.value);//预留比例
	var ekb020=parseFloat(document.all.ekb020.value);//审核扣款
	var ekb011=parseFloat(document.all.ekb011.value);//暂缓拨付
	var ekb027=parseFloat(document.all.ekb027.value);//调整金额
	var ekb028=parseFloat(document.all.ekb028.value);//扣除定金
	var ekb029=parseFloat(document.all.ekb029.value);//支付暂缓拨付款
	var akb070=parseFloat(document.all.akb070.value);//诚信金扣款
	var akb071=parseFloat(document.all.akb071.value);//阳光医保审核扣款
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028-akb070-akb071 ,2);
	if(ekb020<0||akc264<0){//审核扣款
		alert("请输入正确审核扣款");
 		document.all.ekb020.value=0;
  	}
  	var akb0901=document.all.akb0901.value;
  	var akb090=odin.round((akc264)*(akb082),2);
  	if(akb0901>akb090){//取小的
  		document.all.akb090.value=akb090;
  		akb0901=akb090;
  	}
  	else{
  		document.all.akb090.value=akb0901;
  	}
 	document.all.akc264.value=odin.round(akc264-akb0901,2);
}

function ekb011Change(obj){	 
	var akc264; 
	var	akb094=parseFloat(document.all.akb094.value);// 社保支付
	var	akb069=parseFloat(document.all.akb069.value);// 审核扣款(明细)
	var	akb082=parseFloat(document.all.akb082.value);//预留比例
	var ekb020=parseFloat(document.all.ekb020.value);//审核扣款
	var ekb011=parseFloat(document.all.ekb011.value);//暂缓拨付
	var ekb027=parseFloat(document.all.ekb027.value);//调整金额
	var ekb028=parseFloat(document.all.ekb028.value);//扣除定金
	var ekb029=parseFloat(document.all.ekb029.value);//支付暂缓拨付款
	var akb070=parseFloat(document.all.akb070.value);//诚信金扣款
	var akb071=parseFloat(document.all.akb071.value);//阳光医保审核扣款
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028-akb070-akb071 ,2);
	if(ekb011<0||akc264<0){//暂缓拨付
		alert("请输入正确暂缓拨付");
	 	document.all.ekb011.value=0;
	}
  	var akb0901=document.all.akb0901.value;
  	var akb090=odin.round((akc264)*(akb082),2);
  	if(akb0901>akb090){//取小的
  		document.all.akb090.value=akb090;
  		akb0901=akb090;
  	}
  	else{
  		document.all.akb090.value=akb0901;
  	}
 	document.all.akc264.value=odin.round(akc264-akb0901,2);
}
function ekb029Change(obj){	 
	var akc264;
	var	akb094=parseFloat(document.all.akb094.value);// 社保支付
	var	akb069=parseFloat(document.all.akb069.value);// 审核扣款(明细)
	var	akb082=parseFloat(document.all.akb082.value);//预留比例
	var ekb020=parseFloat(document.all.ekb020.value);//审核扣款
	var ekb011=parseFloat(document.all.ekb011.value);//暂缓拨付
	var ekb027=parseFloat(document.all.ekb027.value);//调整金额
	var ekb028=parseFloat(document.all.ekb028.value);//扣除定金
	var ekb029=parseFloat(document.all.ekb029.value);//支付暂缓拨付款
	var akb070=parseFloat(document.all.akb070.value);//诚信金扣款
	var akb071=parseFloat(document.all.akb071.value);//阳光医保审核扣款
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028-akb070-akb071 ,2);
	if(ekb029<0||akc264<0){//支付暂缓拨付款
		alert("请输入正确支付暂缓拨付款");
	 	document.all.ekb029.value=0;
	}
  	var akb0901=document.all.akb0901.value;
  	var akb090=odin.round((akc264)*(akb082),2);
  	if(akb0901>akb090){//取小的
  		document.all.akb090.value=akb090;
  		akb0901=akb090;
  	}
  	else{
  		document.all.akb090.value=akb0901;
  	}
 	document.all.akc264.value=odin.round(akc264-akb0901,2);
}
function ekb028Change(obj){	 
	var akc264;
	var	akb094=parseFloat(document.all.akb094.value);// 社保支付
	var	akb069=parseFloat(document.all.akb069.value);// 审核扣款(明细)
	var	akb082=parseFloat(document.all.akb082.value);//预留比例
	var ekb020=parseFloat(document.all.ekb020.value);//审核扣款
	var ekb011=parseFloat(document.all.ekb011.value);//暂缓拨付
	var ekb027=parseFloat(document.all.ekb027.value);//调整金额
	var ekb028=parseFloat(document.all.ekb028.value);//扣除定金
	var ekb029=parseFloat(document.all.ekb029.value);//支付暂缓拨付款
	var akb070=parseFloat(document.all.akb070.value);//诚信金扣款
	var akb071=parseFloat(document.all.akb071.value);//阳光医保审核扣款
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028-akb070-akb071 ,2);
	if(ekb028<0||akc264<0){//支付暂缓拨付款
		alert("请输入正确扣除定金");
	 	document.all.ekb028.value=0;
	}
  	var akb0901=document.all.akb0901.value;
  	var akb090=odin.round((akc264)*(akb082),2);
  	if(akb0901>akb090){//取小的
  		document.all.akb090.value=akb090;
  		akb0901=akb090;
  	}
  	else{
  		document.all.akb090.value=akb0901;
  	}
 	document.all.akc264.value=odin.round(akc264-akb0901,2);
}
function ekb027Change(){	 
	var akc264;//社保实付
	var	akb094=parseFloat(document.all.akb094.value);// 社保支付
	var	akb069=parseFloat(document.all.akb069.value);// 审核扣款(明细)
	var	akb082=parseFloat(document.all.akb082.value);//预留比例
	var ekb020=parseFloat(document.all.ekb020.value);//审核扣款
	var ekb011=parseFloat(document.all.ekb011.value);//暂缓拨付
	var ekb027=parseFloat(document.all.ekb027.value);//调整金额
	var ekb028=parseFloat(document.all.ekb028.value);//扣除定金
	var ekb029=parseFloat(document.all.ekb029.value);//支付暂缓拨付款
	var akb070=parseFloat(document.all.akb070.value);//诚信金扣款
	var akb071=parseFloat(document.all.akb071.value);//阳光医保审核扣款
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028-akb070-akb071 ,2);
	if(ekb020<0||akc264<0){//审核扣款
		alert("请输入正确审核扣款");
 		document.all.ekb020.value=0;
  	}
  	var akb0901=document.all.akb0901.value;
  	var akb090=odin.round((akc264)*(akb082),2);
  	if(akb0901>akb090){//取小的
  		document.all.akb090.value=akb090;
  		akb0901=akb090;
  	}
  	else{
  		document.all.akb090.value=akb0901;
  	}
 	document.all.akc264.value=odin.round(akc264-akb0901,2);
}

function akb070Change(obj){	 
	var akc264;//社保实付
	var	akb094=parseFloat(document.all.akb094.value);// 社保支付
	var	akb069=parseFloat(document.all.akb069.value);// 审核扣款(明细)
	var	akb082=parseFloat(document.all.akb082.value);//预留比例
	var ekb020=parseFloat(document.all.ekb020.value);//审核扣款
	var ekb011=parseFloat(document.all.ekb011.value);//暂缓拨付
	var ekb027=parseFloat(document.all.ekb027.value);//调整金额
	var ekb028=parseFloat(document.all.ekb028.value);//扣除定金
	var ekb029=parseFloat(document.all.ekb029.value);//支付暂缓拨付款
	var akb070=parseFloat(document.all.akb070.value);//诚信金扣款
	var akb071=parseFloat(document.all.akb071.value);//阳光医保审核扣款
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028-akb070-akb071 ,2);
	if(akb070<0||akc264<0){//诚信金扣款
		alert("请输入正确诚信金扣款");
 		document.all.akb070.value=0;
  	}
  	var akb0901=document.all.akb0901.value;
  	var akb090=odin.round((akc264)*(akb082),2);
  	if(akb0901>akb090){//取小的
  		document.all.akb090.value=akb090;
  		akb0901=akb090;
  	}
  	else{
  		document.all.akb090.value=akb0901;
  	}
 	document.all.akc264.value=odin.round(akc264-akb0901,2);
}

function akb071Change(obj){	 
	var akc264;//社保实付
	var	akb094=parseFloat(document.all.akb094.value);// 社保支付
	var	akb069=parseFloat(document.all.akb069.value);// 审核扣款(明细)
	var	akb082=parseFloat(document.all.akb082.value);//预留比例
	var ekb020=parseFloat(document.all.ekb020.value);//审核扣款
	var ekb011=parseFloat(document.all.ekb011.value);//暂缓拨付
	var ekb027=parseFloat(document.all.ekb027.value);//调整金额
	var ekb028=parseFloat(document.all.ekb028.value);//扣除定金
	var ekb029=parseFloat(document.all.ekb029.value);//支付暂缓拨付款
	var akb070=parseFloat(document.all.akb070.value);//诚信金扣款
	var akb071=parseFloat(document.all.akb071.value);//阳光医保审核扣款
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028-akb070-akb071 ,2);
	if(akb071<0||akc264<0){//阳光医保审核扣款
		alert("请输入正确阳光医保审核扣款");
 		document.all.akb070.value=0;
  	}
  	var akb0901=document.all.akb0901.value;
  	var akb090=odin.round((akc264)*(akb082),2);
  	if(akb0901>akb090){//取小的
  		document.all.akb090.value=akb090;
  		akb0901=akb090;
  	}
  	else{
  		document.all.akb090.value=akb0901;
  	}
 	document.all.akc264.value=odin.round(akc264-akb0901,2);
}

function selectakb022(){
	document.all.akb022.value=document.all.akb0221.value;
}
function selecteae020(){
	document.all.eae020.value=document.all.eae0201.value;
	document.all.eke108.value=document.all.eae0201.value;
}
 

