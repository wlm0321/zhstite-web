 var rowNum = null;
var tab=null;
function beforeTabChange(tabPanel,newTab,currentTab){
   if(newTab.getId()=="tab2"){//核对信息
        tab="tab2";
    	var hkc001=document.all.hkc001.value;
    	var aac001=document.all.aac001.value;
//    	alert(hkc001);
        if(hkc001!=null&&hkc001!=""){
        	iframe.location.href=contextPath+"/pages/civilcheckmgmt/queryresults/Info.jsp?hkc001="+hkc001+"&aac001="+aac001;
        }else{
        	iframe.location.href=contextPath+"/pages/civilcheckmgmt/queryresults/Info.jsp?hkc001=-1&aac001=-1";
        }
    }   
    if(newTab.getId()=="tab3"){//申请信息
    	var hkc001=document.all.hkc001.value;
    	var aac001=document.all.aac001.value;
//    	alert(hkc001);
        tab="tab3";
        if(hkc001!=null&&hkc001!=""){
        	iframe2.location.href=contextPath+"/pages/civilcheckmgmt/queryresults/ApplyInfo.jsp?hkc001="+hkc001+"&aac001="+aac001;
        }else{
        	iframe2.location.href=contextPath+"/pages/civilcheckmgmt/queryresults/ApplyInfo.jsp?hkc001=-1&aac001=-1";
        }
    }    
}	
	function doClick(grid,rowIndex,e){
		rowNum = rowIndex;  
		alert(rowNum);
	}

function query(hkc001){
	//alert(hkc001.value);
	//alert(hkc001);
	var dto={};
	dto.hkc001=hkc001;
	checkPerson(dto,takeSucc,takeFail);
}

//获取已登记信息成功
function takeSucc(response){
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
	
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	odin.setSelectValue("aac004",response.data.aac004);
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	document.all.hkc098.value=response.data.hkc098;
	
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
	var grid=Ext.getCmp("gridItem0").store;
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
  		hkc2_list[i].data.aaa='<a href=javascript:doDelete('+response.data.hkc2Data[i].aac001+');>删除</a>';
	}
	grid.removeAll();
	grid.add(hkc2_list);
	
	//赋值房产信息
//	var grid2=Ext.getCmp("gridItem2").store;
//	if(response.data.hk11Data!=null&&response.data.hk11Data.length>0){
//		var hk11_list=new Array(response.data.hk11Data.length);
//		//alert(response.data.hkc2Data.length);
//		for(var i=0;i<response.data.hk11Data.length;i++){
//			hk11_list[i]=new Ext.data.Record({});
//			hk11_list[i].data.hkc307=response.data.hk11Data[i].hkc307;
//	  		hk11_list[i].data.hkc308=response.data.hk11Data[i].hkc308;
//	  		hk11_list[i].data.hkc058=response.data.hk11Data[i].hkc058;
//	  		hk11_list[i].data.aae019=response.data.hk11Data[i].aae019;
//	  		hk11_list[i].data.aaa='<a href=javascript:Delete2();>删除</a>';
//		}
//		grid2.removeAll();
//		grid2.add(hk11_list);
//	}
	
	//赋值车辆信息
//	var grid3=Ext.getCmp("gridItem3").store;
//	if(response.data.hk12Data!=null&&response.data.hk12Data.length>0){
//		var hk12_list=new Array(response.data.hk12Data.length);
//		//alert(response.data.hkc2Data.length);
//		for(var i=0;i<response.data.hk12Data.length;i++){
//			hk12_list[i]=new Ext.data.Record({});
//			hk12_list[i].data.hkc060=response.data.hk12Data[i].hkc060;
//	  		hk12_list[i].data.hkc061=response.data.hk12Data[i].hkc061;
//	  		hk12_list[i].data.hkc062=response.data.hk12Data[i].hkc062;
//	  		hk12_list[i].data.aae019=response.data.hk12Data[i].aae019;
//	  		hk12_list[i].data.aaa='<a href=javascript:Delete3();>删除</a>';
//		}
//		grid3.removeAll();
//		grid3.add(hk12_list);
//	}
	//赋值金额信息
//	document.all.hkc063.value=response.data.hkc063;
//	document.all.hkc064.value=response.data.hkc064;
//	document.all.hkc065.value=response.data.hkc065;
//	document.all.hkc066.value=response.data.hkc066;
//	document.all.hkc067.value=response.data.hkc067;
	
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
    document.all.hkc098.disabled=true;
    
    //赋值民主评议信息
    odin.setSelectValue("hkc173",response.data.hkc173);
	odin.setSelectValue("hkc174",response.data.hkc174);
	document.all.hkc170.value=response.data.hkc170;
	document.all.hkc171.value=response.data.hkc171;
	document.all.hkc175.value=response.data.hkc175;
	
	//赋值村核对意见
	document.all.hkc185.value=response.data.hkc185;
	document.all.hkc075.value=response.data.hkc075;
	document.all.hkc076.value=response.data.hkc076;
	document.all.hkc052.value=response.data.hkc052;
	document.all.hkc078.value=response.data.hkc078;
	document.all.hkc079.value=response.data.hkc079;
	
	document.all.hkc078_z.value=response.data.hkc078_z;
	document.all.hkc079_z.value=response.data.hkc079_z;
    
    //
//	document.all.aae008.value=response.data.aae008;
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.hkc200.value=response.data.hkc200;
	document.all.hkc301.value=response.data.hkc301;
	document.all.hkc021.value=response.data.hkc021;
	var hkc142=document.all.hkc142.value;
	if(hkc142!="6"){
		document.all.hkc189.value=response.data.hkc096;
		document.all.hkc189.readOnly=true;
	}
	if(hkc142=="1"||hkc142=="2"||hkc142=="8"){
		document.getElementById('civil_payinfo').style.display = "";
	}else{
		document.getElementById('civil_payinfo').style.display = "none";
	}
    
    changeHkc013();
    
    queryInterface();
}




function takeFail(response){
	alert("获取登记信息失败！");
}


function changeHkc013(){
	/*var hkc013=document.all.hkc013.value;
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
	}*/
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

//点击保存调用事件
function audit(){
	var hkc052=document.all.hkc052.value;
	var hkc052_z=document.all.hkc052_z.value;
	if(hkc052==null||hkc052==""){
		alert("请先输入村社区核查意见！");
		return;
	}
	if(hkc052_z==null||hkc052_z==""){
		alert("请先输入镇街道复核意见！");
		return;
	}
//	var benefitListStore=Ext.getCmp("gridItem").store;
//	
// 		
// 		var saveData = new Array(); 
//	 	
//	 	var j=0;   
// 		for(var i=0;i<benefitListStore.data.length;i++){  
//  			saveData[j]={};
//  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
//	  		saveData[j].hkc023=benefitListStore.data.itemAt(i).get('hkc023');
//	  		saveData[j].aae144=benefitListStore.data.itemAt(i).get('aae144');
//	  		saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
//	  		saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
//	  		saveData[j].age=benefitListStore.data.itemAt(i).get('age');
//	  		saveData[j].aac006=benefitListStore.data.itemAt(i).get('aac006');
//	  		saveData[j].aac004=benefitListStore.data.itemAt(i).get('aac004');
//	  		saveData[j].hkc073=benefitListStore.data.itemAt(i).get('hkc073');
//	  		saveData[j].hkc026=benefitListStore.data.itemAt(i).get('hkc026');
//	  		saveData[j].hkc025=benefitListStore.data.itemAt(i).get('hkc025');
//	  		saveData[j].hkc027=benefitListStore.data.itemAt(i).get('hkc027');
//	  		saveData[j].hkc028=benefitListStore.data.itemAt(i).get('hkc028');
//	  		saveData[j].hkc029=benefitListStore.data.itemAt(i).get('hkc029');
//	  		saveData[j].aac011=benefitListStore.data.itemAt(i).get('aac011');
//	  		saveData[j].hkc030=benefitListStore.data.itemAt(i).get('hkc030');
//	  		saveData[j].hkc031=benefitListStore.data.itemAt(i).get('hkc031');
//	  		saveData[j].aae044=benefitListStore.data.itemAt(i).get('aae044');
//	  		saveData[j].hkc032=benefitListStore.data.itemAt(i).get('hkc032');
//	  		saveData[j].hkc033=benefitListStore.data.itemAt(i).get('hkc033');
//	  		saveData[j].eac149=benefitListStore.data.itemAt(i).get('eac149');
//	  		saveData[j].hkc034=benefitListStore.data.itemAt(i).get('hkc034');
//	  		saveData[j].hkc167=benefitListStore.data.itemAt(i).get('hkc167');
//	  		saveData[j].hkc168=benefitListStore.data.itemAt(i).get('hkc168');
//  			j++;	
// 		}	
// 		if(parseInt(j)<=0){
// 			alert("不存在家庭成员信息！")
// 			return false;
// 		}
// 		var gridJsonStr = Ext.util.JSON.encode(saveData);
//        document.all.hkc2Data.value = gridJsonStr;
        
//        var item2=Ext.getCmp("gridItem2").store;
// 		var saveData2 = new Array(); 
//	 	j=0;   
//	 	var hkc058="";
// 		for(var i=0;i<item2.data.length;i++){  
//  			saveData2[j]={};
//  			saveData2[j].hkc307=item2.data.itemAt(i).get('hkc307');
//	  		saveData2[j].hkc308=item2.data.itemAt(i).get('hkc308');
//	  		saveData2[j].hkc058=item2.data.itemAt(i).get('hkc058');
//	  		saveData2[j].aae019=item2.data.itemAt(i).get('aae019');
//	  		saveData2[j].hkc331=item2.data.itemAt(i).get('hkc331');
//	  		saveData2[j].hkc332=item2.data.itemAt(i).get('hkc332');
//	  		hkc058=hkc058+item2.data.itemAt(i).get('hkc058')+";";
//  			j++;	
// 		}	
// 		document.all.hkc055.value=j;
// 		document.all.hkc058.value=hkc058;
// 		if(parseInt(j)>0){
// 		   var gridJsonStr2 = Ext.util.JSON.encode(saveData2);
//        	document.all.hk11Data.value = gridJsonStr2;
//        	//alert(gridJsonStr2);
// 		}
 		
// 		var item3=Ext.getCmp("gridItem3").store;
// 		var saveData3 = new Array(); 
//	 	j=0; 
//	 	var hkc060="";
//	 	var hkc061="";
//	 	var hkc062="";  
// 		for(var i=0;i<item3.data.length;i++){  
//  			saveData3[j]={};
//  			saveData3[j].hkc060=item3.data.itemAt(i).get('hkc060');
//	  		saveData3[j].hkc061=item3.data.itemAt(i).get('hkc061');
//	  		saveData3[j].hkc062=item3.data.itemAt(i).get('hkc062');
//	  		saveData3[j].aae019=item3.data.itemAt(i).get('aae019');
//	  		saveData3[j].hkc333=item3.data.itemAt(i).get('hkc333');
//	  		saveData3[j].hkc334=item3.data.itemAt(i).get('hkc334');
//	  		hkc060=hkc060+item3.data.itemAt(i).get('hkc060')+";";
//	  		hkc061=hkc061+item3.data.itemAt(i).get('hkc061')+";";
//	  		hkc062=hkc062+item3.data.itemAt(i).get('hkc062')+";";
//  			j++;	
// 		}	
// 		document.all.hkc059.value=j;
// 		document.all.hkc060.value=hkc060;
// 		document.all.hkc061.value=hkc061;
// 		document.all.hkc062.value=hkc062;
// 		if(parseInt(j)>0){
// 		   var gridJsonStr3 = Ext.util.JSON.encode(saveData3);
//        	document.all.hk12Data.value = gridJsonStr3;
// 		}
 	odin.submit(TownAuditForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("审核成功！");
	window.returnValue="ok";
	window.close();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}

function doReset(){
	odin.reset();
	return;
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301," aaa102 not in(102,104,106,107,203) ",true);
   }

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}


/////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   
	

function changeHkc018(){
	var hkc018=document.all.hkc018.value;
	if(hkc018=="" || hkc018==0){
		
	}else{
		var hkc014=document.all.hkc014.value;
		if(hkc014==""||hkc014==0){
			
		}else{
			document.all.hkc019.value=(hkc018/hkc014);
		}
		
	}
	
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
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

function changeReadOnly(){
	var hkc142 = document.all.hkc142.value;
//	alert(hkc142);
	if(hkc142=='3'){
		document.all.hkc038.value="";
		document.all.hkc039.value="";
		document.all.hkc040.value="";
		document.all.hkc044.value="";
		document.all.hkc042.value="";
		document.all.hkc046.value="";
		document.all.hkc186.value="";
		Ext.getCmp("hkc038").getEl().dom.readOnly = true;
		Ext.getCmp("hkc039").getEl().dom.readOnly = true;
		Ext.getCmp("hkc040").getEl().dom.readOnly = true;
		Ext.getCmp("hkc044").getEl().dom.readOnly = true;
		Ext.getCmp("hkc042").getEl().dom.readOnly = true;
		Ext.getCmp("hkc046").getEl().dom.readOnly = true;
		Ext.getCmp("hkc186").getEl().dom.readOnly = true;
	}else{
		Ext.getCmp("hkc038").getEl().dom.readOnly = false;
		Ext.getCmp("hkc039").getEl().dom.readOnly = false;
		Ext.getCmp("hkc040").getEl().dom.readOnly = false;
		Ext.getCmp("hkc044").getEl().dom.readOnly = false;
		Ext.getCmp("hkc042").getEl().dom.readOnly = false;
		Ext.getCmp("hkc046").getEl().dom.readOnly = false;
		Ext.getCmp("hkc186").getEl().dom.readOnly = false;
	}
}

function queryInterface(){
	var aac001=document.all.aac001.value;
	var hkc001=document.all.hkc001.value;
	
//	var sql_sb="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='1') and hkc199='1' and aae100='1'";
//	var sql_cg="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='2') and hkc199='2' and aae100='1'";
//	var sql_fg="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='3') and hkc199='3' and aae100='1'";
//	var sql_gj="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='4') and hkc199='4' and aae100='1'";
//	var sql_gs="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='5') and hkc199='5' and aae100='1'";
//	var sql_yh="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='6') and hkc199='6' and aae100='1'";
//	odin.loadPageGridWithQueryParams("gridItem1",{querySQL:sql_sb,sqlType:"SQL"});
//	odin.loadPageGridWithQueryParams("gridItem2",{querySQL:sql_cg,sqlType:"SQL"});
//	odin.loadPageGridWithQueryParams("gridItem3",{querySQL:sql_fg,sqlType:"SQL"});
//	odin.loadPageGridWithQueryParams("gridItem4",{querySQL:sql_gj,sqlType:"SQL"});
//	odin.loadPageGridWithQueryParams("gridItem5",{querySQL:sql_gs,sqlType:"SQL"});
//	odin.loadPageGridWithQueryParams("gridItem6",{querySQL:sql_yh,sqlType:"SQL"});
//	
//	var sql_jtcy="select s.aac003 aac003,s.aae135 aae135,t.hkc001,t.aac001,t.hkc023,t.hkc072,"+
//	"t.hkc024,t.hkc025,t.hkc026,t.hkc027,t.hkc028,t.hkc029,t.hkc030,t.hkc031,t.aae044,t.hkc032,"+
//	"t.hkc033,t.eac149,t.hkc034,t.hkc035,t.hkc036,t.hkc037,t.hkc073,t.prseno,t.hkc167,t.hkc168,"+
//	"t.aac011 from hk02 t,ac01 s where t.aac001=s.aac001 and t.hkc001 in (select hkc001 from hk01 "+
//	"where hkc001="+hkc001+" and aae100='1') order by aae135";
//	odin.loadPageGridWithQueryParams("grid0",{querySQL:sql_jtcy,sqlType:"SQL"});
	
	var sql_jkxx="select aac003,aae135,"+
		"case when sum(sb_hkc201) is null then '暂无信息' when sum(sb_hkc201)>0 then '是' else '否' end sb_hkc201,"+
       	"case when sum(sb_hkc202) is null then '暂无信息' when sum(sb_hkc202)>0 then '是' else '否' end sb_hkc202,"+
        "case when sum(cg_)=0 then '暂无信息' else (case when sum(cg_num)>0 then '有' else '无' end) end cg_,"+
       	"case when sum(fg_)=0 then '暂无信息' else (case when sum(fg_num)>0 then '有' else '无' end) end fg_,"+
       	"case when sum(gj_)=0 then '暂无信息' else (case when sum(gj_num)>0 then '有' else '无' end) end gj_,"+
       	"case when sum(gs_)=0 then '暂无信息' else (case when sum(gs_num)>0 then '有' else '无' end) end gs_,"+
       	"(select sbp_public.f_Get_Codeview('HKC602', hkc602) from ea52  where hkc001 ="+hkc001+" ) yh_,"+
       	"case when sum(cg_)=0 then null else (sum(cg_num)) end cg_num,"+
       	"case when sum(fg_)=0 then null else (sum(fg_num)) end fg_num "+
       	" from (select distinct a.aac003,a.aae135,"+
       	"(select hkc201 from hk30 where hkc199='1' and hkc198=a.hkc198 and hkc199=a.hkc199) sb_hkc201,"+
       	"(select hkc202 from hk30 where hkc199='1' and hkc198=a.hkc198 and hkc199=a.hkc199) sb_hkc202,"+
       	"(select count(1) from hk30 where hkc199='2' and hkc198=a.hkc198 and hkc199=a.hkc199) cg_,"+
       	"(select count(1) from hk30 where hkc199='2' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) cg_num,"+
       	"(select count(1) from hk30 where hkc199='3' and hkc198=a.hkc198 and hkc199=a.hkc199) fg_,"+
       	"(select count(1) from hk30 where hkc199='3' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) fg_num,"+
       	"(select count(1) from hk30 where hkc199='4' and hkc198=a.hkc198 and hkc199=a.hkc199) gj_,"+
       	"(select count(1) from hk30 where hkc199='4' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) gj_num,"+
       	"(select count(1) from hk30 where hkc199='5' and hkc198=a.hkc198 and hkc199=a.hkc199) gs_,"+
       	"(select count(1) from hk30 where hkc199='5' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) gs_num "+
       	//"(select hkc602 from ea52 where hkc001 = b.hkc001) hkc602,"+
       	//"(select count(1) from hk30 where hkc199='6' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) yh_num "+
  		"from hk30 a, hk29 b where a.hkc198 = b.hkc198 and a.aae135=b.aae135 and a.aae100 = '1'"+
   		"and b.hkc001 ="+hkc001+") group by aac003,aae135 order by aae135";
//   		odin.alert(sql_jkxx);
	odin.loadPageGridWithQueryParams("gridItem1",{querySQL:sql_jkxx,sqlType:"SQL"});
}

