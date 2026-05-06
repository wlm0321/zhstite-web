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
//	odin.formClear(document.AllocateMonthlyForm);
	aka018=document.all.aka018.value;
	document.all.eke108.value=document.all.eae0201.value;
	var eke108 = document.all.eke108.value;
//	if(eke108 == "100"){
//		onQueryQB();
//	}else{
		var queryDTO = {};
   			//queryDTO.ake056_bg = document.all.ake056_bg.value;
   			//queryDTO.ake056_ed = document.all.ake056_ed.value;
			//queryDTO.ekf004 = document.all.ekf004.value;
			queryDTO.aaz107 = document.all.aaz107.value;
			queryDTO.akb022 = document.all.akb0221.value;
			queryDTO.aka018 = document.all.aka018.value; 
    		queryDTO.aka028 = document.all.aka028.value;
    		queryDTO.eke108 = document.all.eke108.value;
     	    queryDTO.eke111_bg = document.all.eke111_bg.value;
     	    queryDTO.eke111_ed = document.all.eke111_ed.value;
		query(queryDTO,querySuccess,null);
//	}
	
}

function querySuccess(response){
	var aaz272 ="";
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
//		alert("aaz272 "+(response.data[i]).aaz272);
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
    
    
	 
			if(i==response.data.length-1){
				aaz272=aaz272+response.data[i].aaz272	;
			}else{
 			 	aaz272=aaz272+","+response.data[i].aaz272;
			}
 		 
 		
		
	}
	document.all.aaz272.value = aaz272;
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
function onSave(){ 
			document.all.type.value='2';//表示生成结算数据
			document.all.aae030.value=document.all.eke111_bg.value.replace(/-/g,"");
			document.all.aae031.value=document.all.eke111_ed.value.replace(/-/g,"");
			clflag='1';
		  	odin.getGridJsonData("grid1");
		  	odin.submit(document.AllocateMonthly215Form,saveSuccess,failsave);
//		  	allprintnew();
		  	
}


function allprintnew(){
	
 		if(document.all.eke111_bg.value.replace(/(^\s*)|(\s*$)/g, "").length<8){
 			alert("请先填写正确拨付年月");
 			return;
 		}
 	   	var bfny=document.all.eke111_bg.value.substr(0,4)+"年"+document.all.eke111_bg.value.substr(5,2)+"月"+document.all.eke111_bg.value.substr(8,2)+"日";;
		if(document.all.eke111_ed.value.replace(/(^\s*)|(\s*$)/g, "").length>5){
			bfny=bfny+"-"+document.all.eke111_ed.value.substr(0,4)+"年"+document.all.eke111_ed.value.substr(5,2)+"月"+document.all.eke111_ed.value.substr(8,2)+"日";;
 		}
 		var ake056_bg = document.all.eke111_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
 		var ake056_ed = document.all.eke111_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
 		var aaz107 = document.all.aaz107.value;
 		if(aaz107 == null || aaz107==""){
 			aaz107 = "-1";
 		}
 		var aae011 = document.all.aae011.value;
 		if(aae011 == null || aae011==""){
 			aae011 = "-1";
 		}
 		var eke108 = document.all.eae020.value;
 		if(eke108=="100"){
 			eke108 ="'20','25','27'";
 		}else if(eke108=="20"){
 			eke108 ="20";
 		}else if(eke108=="25"){
 			eke108 ="25";
 		}else if(eke108=="27"){
 			eke108 ="27";
 		}
 		var ekf004 = "";
 		if(ekf004 == null || ekf004==""){
 			ekf004 = "-1";
 		}
 		var akb022 = document.all.akb022.value;
 		var operatename = document.all.operatename.value;
 		odin.billPrint("JX03010060","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" akb022 "+akb022+" bfny  "+bfny+ " jbr "+operatename+ " aae044 "+"全部定点机构",true);
		odin.billPrint("JX03010061","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" akb022 "+akb022+" bfny  "+bfny+ " jbr "+operatename,true);
		odin.billPrint("JX03010062","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" akb022 "+akb022+" bfny  "+bfny+ " jbr "+operatename,true);
		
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
	doTime(obj);
	if(obj.value==""){
		return false;
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	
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
	
	var akb094=ds.itemAt(rowIndex).get("akb094");
	var ekb036 = ds.itemAt(rowIndex).get("ekb036");
	var ekb034 = ds.itemAt(rowIndex).get("ekb034");
	var ekb016 = ds.itemAt(rowIndex).get("ekb016");
	var ekb001a = ds.itemAt(rowIndex).get("ekb001a");
	var ekb001b = ds.itemAt(rowIndex).get("ekb001b");
	document.all.jbjjx.value=akb094-ekb036-ekb034-ekb016;
	document.all.hjzf.value=akb094+ekb001b;
	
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
	if(odin.round(akb094-ekb020-akb090-ekb011,2)<0){
		alert("请输入正确扣款金额");
		document.all.ekb011.value='0';
	    document.all.akc264.value=odin.round(akb094-ekb020-akb090-ekb011-akb069,2);
		return;
	}
	document.all.akc264.value=odin.round(akb094-ekb020-akb090-ekb011-akb069,2);
}
function doChange(){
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
		
	 	dto.aaz272=document.all.aaz272.value;
	 	dto.akc264=document.all.akc264.value;
	 	dto.akb090=document.all.akb090.value;
	 	dto.aae013=document.all.aae013.value;
     	dto.ekb020=document.all.ekb020.value; //审核扣款
 	 	dto.ekb011=document.all.ekb011.value;// 暂缓拨付
 		dto.ekb029=document.all.ekb029.value;// 支付暂缓拨付款
 		dto.ekb027=document.all.ekb027.value;// 调整金额
 		dto.ekb028=document.all.ekb028.value;// 扣除定金
 	saveTiaoZhen(dto,succ1,null);
 }
function succ1(){
	alert("保存月结算数据成功");
// 	odin.formClear(document.AllocateMonthlyForm);
 	onQuery( );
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
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028 ,2);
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
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028 ,2);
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
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028 ,2);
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
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028 ,2);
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
	akc264=odin.round(akb094-ekb020-akb069-ekb011+ekb029+ekb027-ekb028 ,2);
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
function selectakb022(){
	document.all.akb022.value=document.all.akb0221.value;
}
function selecteae020(){
	document.all.eae020.value=document.all.eae0201.value;
	document.all.eke108.value=document.all.eae0201.value;
	
}


 

