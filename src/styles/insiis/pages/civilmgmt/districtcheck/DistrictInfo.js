function query(){
	var aac001=document.all.aac001.value;
	var hkc001=document.all.hkc001.value;
	var aaa121=document.all.aaa121.value;
	var dto={};
	dto.aac001=aac001;
	dto.hkc001=hkc001;
	dto.aaa121=aaa121;
	takeInfo(dto,takeSucc,takeFail);
}

//获取已登记信息成功
function takeSucc(response){
	
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac004.value=response.data.aac004;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	document.all.hkc098.value=response.data.hkc098;
	
	document.all.aae006.value=response.data.aae006;
	
	odin.setSelectValue("aab301",response.data.aab301);
	//getEab009();
	odin.setSelectValue("eab009",response.data.eab009);
	//getEab030();
	odin.setSelectValue("eab030",response.data.eab030);
	
	//赋值支付信息
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.hkc200.value=response.data.hkc200;
	document.all.hkc301.value=response.data.hkc301;
	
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
	
	var hkc020=response.data.hkc020;
	
	document.all.hkc188.value=response.data.hkc188;
	
	//用电户号
	document.all.hkc321.value=response.data.hkc321;
	//用电户名
	document.all.hkc322.value=response.data.hkc322;
	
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
    document.all.hkc021.value=response.data.hkc021;       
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
	grid.add(hkc2_list);
	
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
    document.all.hkc077.value=response.data.hkc096;
    document.all.hkc097.value=response.data.hkc097;
    document.all.hkc098.value=response.data.hkc098;
    document.all.hkc176.value=response.data.hkc176;
    document.all.hkc179.value=response.data.hkc179;
    document.all.hkc180.value=response.data.hkc180;
    document.all.hkc181.value=response.data.hkc181;
    document.all.hkc182.value=response.data.hkc182;
    document.all.hkc183.value=response.data.hkc183;
	
	//赋值村核对意见
	document.all.hkc185.value=response.data.hkc185;
	document.all.hkc075.value=response.data.hkc075;
	//document.all.hkc076.value=response.data.hkc076;
	document.all.hkc052.value=response.data.hkc052;
	document.all.hkc078.value=response.data.hkc078;
	document.all.hkc079.value=response.data.hkc079;
    
    //赋值镇审批意见
    document.all.hkc189.value=response.data.hkc189;
    document.all.hkc052_z.value=response.data.hkc052_z;
    document.all.hkc078_z.value=response.data.hkc078_z;
    document.all.hkc079_z.value=response.data.hkc079_z;
    
    //赋值镇区 经办人和经办时间
    document.all.hkc078_q.value=response.data.hkc078_q;
    document.all.hkc079_q.value=response.data.hkc079_q;
    changeHkc013();
}

function takeFail(response){
	odin.showErrorMessage(response);
}

//复选框值处理
function checkHKC020(){
	var hkc020_1=document.all.hkc020_1.checked;
	var hkc020_2=document.all.hkc020_2.checked;
	var hkc020_3=document.all.hkc020_3.checked;
	var hkc020_4=document.all.hkc020_4.checked;
	var hkc020_5=document.all.hkc020_5.checked;
	var hkc020="";
	if(hkc020_1){
		hkc020="1";
	}
	if(hkc020_2){
		hkc020=hkc020+"2";
	}
	if(hkc020_3){
		hkc020=hkc020+"3";
	}
	if(hkc020_4){
		hkc020=hkc020+"4";
	}
	if(hkc020_5){
		hkc020=hkc020+"5";
	}
	//alert(hkc020.length);
	document.all.hkc020.value=hkc020;
}


function audit(){
	var hkc052=document.all.hkc052_q.value;
	var hkc053=document.all.hkc053.value;
	var hkc078=document.all.hkc078_q.value;
	var hkc079=document.all.hkc079_q.value;
	if(hkc052==""){
		alert("请先输入审核意见！");
		return;
	}
	if(hkc053==""){
		alert("请选择审核结果！");
		return;
	}
	if(hkc078==""){
		alert("请先输入经办人！");
		return;
	}
	if(hkc079==""){
		alert("请先输入经办日期！");
		return;
	}
	if(hkc053=="1"){//审核通过
	   var hkc076=document.all.hkc076.value;
	   var hkc077=document.all.hkc077.value;
	   if(hkc076==null||hkc076==""){
	   	   alert("请先输入待遇享受开始时间!");
	   	   return;
	   }
	   if(hkc077==null||hkc077==""){
	   	   alert("请先输入批准待遇金额!");
	   	   return;
	   }
		
	}
	odin.submit(DistrictCheckForm,auditSucc,auditFail);
}


function auditSucc(response){
	alert("审核成功！");
	window.returnValue="ok";
	window.close();
}

function auditFail(response){
	odin.showErrorMessage(response);
}

function changeHkc013(){
	var hkc013=document.all.hkc013.value;
	if(hkc013!=null&&hkc013=="3"){//为混合家庭
		document.getElementById("div_table").style.display="";
		document.getElementById("div_table2").style.display="";
		document.getElementById("hkc098SpanId").style.display="none";
		document.getElementsByName("hkc098")[0].style.display="none";
	}else{
		document.getElementById("div_table").style.display="none";
		document.getElementById("div_table2").style.display="none";
		document.getElementById("hkc098SpanId").style.display="";
		document.getElementsByName("hkc098")[0].style.display="";
	}
}
//日期格式处理
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

