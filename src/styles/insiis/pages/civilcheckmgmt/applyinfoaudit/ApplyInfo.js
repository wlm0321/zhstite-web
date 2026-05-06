
function query(aac001){
	var dto={};
    dto.hkc001=document.all.hkc001.value;
    dto.aac001=aac001;
    dto.flag=null;
    dto.hkc142=document.all.hkc142.value;
	checkPerson(dto,checkPersonSucc,checkPersonFail);
}
//校验人员信息
function checkPersonSucc(response){
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	
	
	//判断是否具有校验不通过的信息
	if(response.data.message!=null&&response.data.message!=""){
		odin.alert(response.data.message);
		odin.reset();
		return;
	}
	odin.setSelectValue("hkc142",response.data.hkc142);
	if(response.data.hkc142=='7'||response.data.hkc142=='2'){
		document.getElementById("dbbz").style.display="";
	}
	if(response.data.hkc142=='8'){
		document.getElementById("jtgxzc").style.display="";
		var gxzc = response.data.expsum;
	var hkc176 = response.data.hkc176;
	var nrjzc =  gxzc/hkc176;
	var rjzc = nrjzc/12;
	var hkc095 = response.data.hkc095;
	var rjce = parseFloat(hkc095)-parseFloat(rjzc);
	if(rjce<=0){
		rjce=0;
	}
	document.all.rjzc.value=rjzc.toFixed(2);
	document.all.rjce.value=rjce.toFixed(2);
	}
	
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac004.value=response.data.aac004;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	document.all.hkc098.value=response.data.hkc098;
	document.all.hkc099.value=response.data.hkc098*2;
	document.all.aae006.value=response.data.aae006;
	odin.setSelectValue("aab301",response.data.aab301);
	getEab009();
	odin.setSelectValue("eab009",response.data.eab009);
	getEab030();
	odin.setSelectValue("eab030",response.data.eab030);
	
	//赋值申请人基本信息
	document.all.hkc001.value=response.data.hkc001;
	document.all.hkc700.value=response.data.hkc700;
	document.all.hkc701.value=response.data.hkc701;
	document.all.hkc702.value=response.data.hkc702;
	odin.setSelectValue("hkc009",response.data.hkc009);
	odin.setSelectValue("hkc010",response.data.hkc010);
	odin.setSelectValue("hkc012",response.data.hkc012);
	odin.setSelectValue("hkc013",response.data.hkc013);
	document.all.hkc014.value=response.data.hkc014;	   		
	odin.setSelectValue("hkc015",response.data.hkc015);
	odin.setSelectValue("hkc016",response.data.hkc016);
	odin.setSelectValue("hkc017",response.data.hkc017);
	document.all.hkc018.value=response.data.hkc018;
	document.all.hkc019.value=response.data.hkc019;
	document.all.hkc070.value=response.data.hkc070;
	document.all.hkc071.value=response.data.hkc071;
	
	odin.setSelectValue("hkc187",response.data.hkc187);
	document.all.hkc188.value=response.data.hkc188;
	var hkc020=response.data.hkc020;
	
	//处理帮扶意愿复选框问题
	if(hkc020!=null&&hkc020!=""){
		for(var i=0;i<hkc020.length;i++){
			//alert(hkc020.substr(i,1));
			if(hkc020.substr(i,1)=="1"){
				document.all.hkc020_1.checked=true;
			}
			if(hkc020.substr(i,1)=="2"){
				document.all.hkc020_2.checked=true;
			}
			if(hkc020.substr(i,1)=="3"){
				document.all.hkc020_3.checked=true;
			}
			if(hkc020.substr(i,1)=="4"){
				document.all.hkc020_4.checked=true;
			}
			if(hkc020.substr(i,1)=="5"){
				document.all.hkc020_5.checked=true;
			}
		}
		document.all.hkc020.value=hkc020;
		
	}	   		
    //document.all.hkc021.value=response.data.hkc021;       
    document.all.hkc022.value=response.data.hkc022;     
           
	//赋值家庭成员信息
	var grid=Ext.getCmp("gridItem").store;
	var hkc2_list=new Array(response.data.hkc2Data.length);
	//alert(response.data.hkc2Data.length);
	for(var i=0;i<response.data.hkc2Data.length;i++){
		hkc2_list[i]=new Ext.data.Record({});
		hkc2_list[i].data.aac001=response.data.hkc2Data[i].aac001;
  		hkc2_list[i].data.hkc023=response.data.hkc2Data[i].hkc023;
  		hkc2_list[i].data.aae144=response.data.hkc2Data[i].hkc072;
  		hkc2_list[i].data.aac003=response.data.hkc2Data[i].aac003;
  		//alert(response.data.hkc2Data[i]);
  		hkc2_list[i].data.aae135=response.data.hkc2Data[i].aae135;
  		hkc2_list[i].data.age=response.data.hkc2Data[i].age;
  		var aac006=response.data.hkc2Data[i].aac006;
  		if(aac006!=""){
  			hkc2_list[i].data.aac006=aac006.substring(0,4)+"-"+aac006.substring(4,6)+"-"+aac006.substring(6,8);
  		}
  		//alert(response.data.hkc2Data[i].aac006);
  		hkc2_list[i].data.aac004=response.data.hkc2Data[i].aac004;
  		hkc2_list[i].data.hkc073=response.data.hkc2Data[i].hkc073;
  		hkc2_list[i].data.hkc026=response.data.hkc2Data[i].hkc026;
  		hkc2_list[i].data.hkc025=response.data.hkc2Data[i].hkc025;
  		hkc2_list[i].data.hkc027=response.data.hkc2Data[i].hkc027;
  		hkc2_list[i].data.hkc028=response.data.hkc2Data[i].hkc028;
  		hkc2_list[i].data.hkc029=response.data.hkc2Data[i].hkc029;
  		hkc2_list[i].data.aac011=response.data.hkc2Data[i].aac011;
  		hkc2_list[i].data.hkc030=response.data.hkc2Data[i].hkc030;
  		hkc2_list[i].data.hkc031=response.data.hkc2Data[i].hkc031;
  		hkc2_list[i].data.aae044=response.data.hkc2Data[i].aae044;
  		hkc2_list[i].data.hkc032=response.data.hkc2Data[i].hkc032;
  		hkc2_list[i].data.hkc033=response.data.hkc2Data[i].hkc033;
  		hkc2_list[i].data.eac149=response.data.hkc2Data[i].eac149;
  		hkc2_list[i].data.hkc034=response.data.hkc2Data[i].hkc034;
  		hkc2_list[i].data.hkc167=response.data.hkc2Data[i].hkc167;
  		hkc2_list[i].data.hkc168=response.data.hkc2Data[i].hkc168;
	}
	grid.removeAll();
	grid.add(hkc2_list);
	
	
	//赋值房产信息
	var grid2=Ext.getCmp("gridItem2").store;
	if(response.data.hk11Data!=null&&response.data.hk11Data.length>0){
		var hk11_list=new Array(response.data.hk11Data.length);
		//alert(response.data.hkc2Data.length);
		for(var i=0;i<response.data.hk11Data.length;i++){
			hk11_list[i]=new Ext.data.Record({});
			hk11_list[i].data.hkc307=response.data.hk11Data[i].hkc307;
	  		hk11_list[i].data.hkc308=response.data.hk11Data[i].hkc308;
	  		hk11_list[i].data.hkc058=response.data.hk11Data[i].hkc058;
	  		hk11_list[i].data.aae019=response.data.hk11Data[i].aae019;
	  		hk11_list[i].data.hkc331=response.data.hk11Data[i].hkc331;
	  		hk11_list[i].data.hkc332=response.data.hk11Data[i].hkc332;
		}
		grid2.removeAll();
		grid2.add(hk11_list);
	}
	
	//赋值车辆信息
	var grid3=Ext.getCmp("gridItem3").store;
	if(response.data.hk12Data!=null&&response.data.hk12Data.length>0){
		var hk12_list=new Array(response.data.hk12Data.length);
		//alert(response.data.hkc2Data.length);
		for(var i=0;i<response.data.hk12Data.length;i++){
			hk12_list[i]=new Ext.data.Record({});
			hk12_list[i].data.hkc060=response.data.hk12Data[i].hkc060;
	  		hk12_list[i].data.hkc061=response.data.hk12Data[i].hkc061;
	  		hk12_list[i].data.hkc062=response.data.hk12Data[i].hkc062;
	  		hk12_list[i].data.aae019=response.data.hk12Data[i].aae019;
	  		hk12_list[i].data.hkc333=response.data.hk12Data[i].hkc333;
	  		hk12_list[i].data.hkc334=response.data.hk12Data[i].hkc334;
		}
		grid3.removeAll();
		grid3.add(hk12_list);
	}
	//赋值金额信息
	document.all.hkc063.value=response.data.hkc063;
	document.all.hkc064.value=response.data.hkc064;
	document.all.hkc065.value=response.data.hkc065;
	document.all.hkc066.value=response.data.hkc066;
	document.all.hkc067.value=response.data.hkc067;
	
	//赋值家庭收入信息
	
	document.all.hkc038.value=response.data.hkc038;
	document.all.hkc039.value=response.data.hkc039;
	document.all.hkc040.value=response.data.hkc040;
	document.all.hkc044.value=response.data.hkc044;
	document.all.hkc042.value=response.data.hkc042;
	document.all.hkc046.value=response.data.hkc046;
	document.all.hkc041.value=response.data.hkc041;
	document.all.hkc043.value=response.data.hkc043;
	document.all.hkc045.value=response.data.hkc045;
	document.all.hkc047.value=response.data.hkc047;
	document.all.hkc048.value=response.data.hkc048;
	document.all.hkc049.value=response.data.hkc049;
	document.all.hkc186.value=response.data.hkc186;
	
	//赋值附加信息2
    document.all.hkc144.value=response.data.hkc144;
    document.all.hkc145.value=response.data.hkc145;
    document.all.hkc146.value=response.data.hkc146;
    document.all.hkc154.value=response.data.hkc154;
    document.all.hkc155.value=response.data.hkc155;
    document.all.hkc156.value=response.data.hkc156;
    document.all.hkc157.value=response.data.hkc157;
    document.all.hkc158.value=response.data.hkc158;
    document.all.hkc159.value=response.data.hkc159;
    document.all.hkc161.value=response.data.hkc161;
    document.all.hkc162.value=response.data.hkc162;
    document.all.hkc163.value=response.data.hkc163;
    document.all.hkc164.value=response.data.hkc164;
    document.all.hkc165.value=response.data.hkc165;
    document.all.hkc166.value=response.data.hkc166;
    
    //赋值家庭收入汇总情况
    //赋值村/社区审批意见
    odin.setSelectValue("hkc090",response.data.hkc090); 
    document.all.hkc091.value=response.data.hkc091;
    document.all.hkc092.value=response.data.hkc092;
    document.all.hkc093.value=response.data.hkc093;
    document.all.hkc094.value=response.data.hkc094;
    document.all.hkc095.value=response.data.hkc095;
    document.all.hkc096.value=response.data.hkc096;
    document.all.hkc097.value=response.data.hkc097;
    document.all.hkc098.value=response.data.hkc098;
    document.all.hkc176.value=response.data.hkc176;
    document.all.hkc179.value=response.data.hkc179;
    document.all.hkc180.value=response.data.hkc180;
    document.all.hkc181.value=response.data.hkc181;
    document.all.hkc182.value=response.data.hkc182;
    document.all.hkc183.value=response.data.hkc183;
	
	//
//	document.all.aae008.value=response.data.aae008;
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.hkc200.value=response.data.hkc200;
	document.all.hkc301.value=response.data.hkc301;
	document.all.hkc021.value=response.data.hkc021;
	var hkc142=document.all.hkc142.value;
	if(hkc142=="1"||hkc142=="2"||hkc142=="8"){
		document.getElementById('civil_payinfo').style.display = "";
	}else{
		document.getElementById('civil_payinfo').style.display = "none";
	}
}



function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

function save(){
	var aac001=document.all.aac001.value;
	if(aac001==null||aac001==""){
		alert("请先选择人员！");
		return;
	}
	var hkc142=document.all.hkc142.value;
	if(hkc142=='2'){
		var hkc095=document.all.hkc095.value;
		var hkc099=document.all.hkc099.value;
		if(parseFloat(hkc095)>parseFloat(hkc099)){
			alert("该申请家庭月人均收入大于"+hkc099+"(标准的200%)");
			return false;
		}
	}
	odin.submit(ApplyInfoAuditForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("审核成功！");
	var obj={};
	obj.aac001=document.all.aac001.value;
	obj.aac003=document.all.aac003.value;
	obj.aae135=document.all.aae135.value;
	obj.ok="ok";
	window.returnValue=obj;
	window.close();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.eab030.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

//function changeReadOnly(){
//	var hkc142 = document.all.hkc142.value;
////	alert(hkc142);
//	if(hkc142=='3'){
//		document.all.hkc038.value="";
//		document.all.hkc039.value="";
//		document.all.hkc040.value="";
//		document.all.hkc044.value="";
//		document.all.hkc042.value="";
//		document.all.hkc046.value="";
//		document.all.hkc186.value="";
//		Ext.getCmp("hkc038").getEl().dom.readOnly = true;
//		Ext.getCmp("hkc039").getEl().dom.readOnly = true;
//		Ext.getCmp("hkc040").getEl().dom.readOnly = true;
//		Ext.getCmp("hkc044").getEl().dom.readOnly = true;
//		Ext.getCmp("hkc042").getEl().dom.readOnly = true;
//		Ext.getCmp("hkc046").getEl().dom.readOnly = true;
//		Ext.getCmp("hkc186").getEl().dom.readOnly = true;
//	}else{
//		Ext.getCmp("hkc038").getEl().dom.readOnly = false;
//		Ext.getCmp("hkc039").getEl().dom.readOnly = false;
//		Ext.getCmp("hkc040").getEl().dom.readOnly = false;
//		Ext.getCmp("hkc044").getEl().dom.readOnly = false;
//		Ext.getCmp("hkc042").getEl().dom.readOnly = false;
//		Ext.getCmp("hkc046").getEl().dom.readOnly = false;
//		Ext.getCmp("hkc186").getEl().dom.readOnly = false;
//	}
//}


