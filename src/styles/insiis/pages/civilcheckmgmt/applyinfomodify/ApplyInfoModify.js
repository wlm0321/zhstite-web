
function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	odin.setSelectValue("aac004",record.aac004);
	document.all.aac001.value=aac001;
	openApplyInfoList();
//	checkPerson(aac001,checkPersonSucc,checkPersonFail);
}

function doReset(){
	odin.reset();
}

function openApplyInfoList(){
	var aac001=document.all.aac001.value;
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/applyinfomodify/ApplyInfoList.jsp?aac001="+aac001,window,"status:no;scroll:yes;dialogWidth:480px;dialogHeight:330px");
	if(rs!=null){
//		alert(rs.hkc001+"=="+rs.hkc142);
		if(rs.hkc001!=null&&rs.hkc001!=""){
			document.all.hkc001.value=rs.hkc001;
		}
		if(rs.hkc142!=null&&rs.hkc142!=""){
			document.all.hkc142.value=rs.hkc142;
		}
		var dto={};
    	dto.hkc001=document.all.hkc001.value;
    	dto.aac001=aac001;
    	dto.flag=null;
    	dto.hkc142=document.all.hkc142.value;
    	checkPerson(dto,checkPersonSucc,checkPersonFail);
//		queryInfo(dto,querySucc,queryFail);
	}else{
		alert("该人员没有可以修改的有效信息\n或没有选择要查询的核对类型信息!")
		odin.reset();
	}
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
	if(response.data.hkc142=="8"){
		document.getElementById("gxzc").style.display="";
		document.getElementById("gxzc1").style.display="";
		document.all.hkc502.value=response.data.hkc502;
		document.all.hkc503.value=response.data.hkc503;
		document.all.hkc504.value=response.data.hkc504;
		document.all.hkc505.value=response.data.hkc505;
		document.all.hkc509.value=response.data.hkc509;
		document.all.hkc096.value=response.data.hkc096;
		document.all.hkc510.value=response.data.hkc503+response.data.hkc509-response.data.hkc502-response.data.hkc504;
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
  		hkc2_list[i].data.aaa='<a href=javascript:doDelete('+response.data.hkc2Data[i].aac001+');>删除</a>';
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
	  		hk11_list[i].data.aaa='<a href=javascript:Delete2();>删除</a>';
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
	  		hk12_list[i].data.aaa='<a href=javascript:Delete3();>删除</a>';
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
	if(hkc142=="1"||hkc142=="2"){
		document.getElementById('civil_payinfo').style.display = "";
	}else{
		document.getElementById('civil_payinfo').style.display = "none";
	}
	
	calHome();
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
	var benefitListStore=Ext.getCmp("gridItem").store;
	
 		
 		var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
  			saveData[j]={};
  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
	  		saveData[j].hkc023=benefitListStore.data.itemAt(i).get('hkc023');
	  		saveData[j].aae144=benefitListStore.data.itemAt(i).get('aae144');
	  		saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
	  		saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
	  		saveData[j].age=benefitListStore.data.itemAt(i).get('age');
	  		saveData[j].aac006=benefitListStore.data.itemAt(i).get('aac006');
	  		saveData[j].aac004=benefitListStore.data.itemAt(i).get('aac004');
	  		saveData[j].hkc073=benefitListStore.data.itemAt(i).get('hkc073');
	  		saveData[j].hkc026=benefitListStore.data.itemAt(i).get('hkc026');
	  		saveData[j].hkc025=benefitListStore.data.itemAt(i).get('hkc025');
	  		saveData[j].hkc027=benefitListStore.data.itemAt(i).get('hkc027');
	  		saveData[j].hkc028=benefitListStore.data.itemAt(i).get('hkc028');
	  		saveData[j].hkc029=benefitListStore.data.itemAt(i).get('hkc029');
	  		saveData[j].aac011=benefitListStore.data.itemAt(i).get('aac011');
	  		saveData[j].hkc030=benefitListStore.data.itemAt(i).get('hkc030');
	  		saveData[j].hkc031=benefitListStore.data.itemAt(i).get('hkc031');
	  		saveData[j].aae044=benefitListStore.data.itemAt(i).get('aae044');
	  		saveData[j].hkc032=benefitListStore.data.itemAt(i).get('hkc032');
	  		saveData[j].hkc033=benefitListStore.data.itemAt(i).get('hkc033');
	  		saveData[j].eac149=benefitListStore.data.itemAt(i).get('eac149');
	  		saveData[j].hkc034=benefitListStore.data.itemAt(i).get('hkc034');
	  		saveData[j].hkc167=benefitListStore.data.itemAt(i).get('hkc167');
	  		saveData[j].hkc168=benefitListStore.data.itemAt(i).get('hkc168');
  			j++;	
 		}	
 		if(parseInt(j)<=0){
 			alert("不存在家庭成员信息！")
 			return false;
 		}
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.hkc2Data.value = gridJsonStr;
        
        var item2=Ext.getCmp("gridItem2").store;
 		var saveData2 = new Array(); 
	 	j=0;   
	 	var hkc058="";
 		for(var i=0;i<item2.data.length;i++){  
  			saveData2[j]={};
  			saveData2[j].hkc307=item2.data.itemAt(i).get('hkc307');
	  		saveData2[j].hkc308=item2.data.itemAt(i).get('hkc308');
	  		saveData2[j].hkc058=item2.data.itemAt(i).get('hkc058');
	  		saveData2[j].aae019=item2.data.itemAt(i).get('aae019');
	  		saveData2[j].hkc331=item2.data.itemAt(i).get('hkc331');
	  		saveData2[j].hkc332=item2.data.itemAt(i).get('hkc332');
	  		hkc058=hkc058+item2.data.itemAt(i).get('hkc058')+";";
  			j++;	
 		}	
 		document.all.hkc055.value=j;
 		document.all.hkc058.value=hkc058;
 		if(parseInt(j)>0){
 		   var gridJsonStr2 = Ext.util.JSON.encode(saveData2);
        	document.all.hk11Data.value = gridJsonStr2;
        	//alert(gridJsonStr2);
 		}
 		
 		var item3=Ext.getCmp("gridItem3").store;
 		var saveData3 = new Array(); 
	 	j=0; 
	 	var hkc060="";
	 	var hkc061="";
	 	var hkc062="";  
 		for(var i=0;i<item3.data.length;i++){  
  			saveData3[j]={};
  			saveData3[j].hkc060=item3.data.itemAt(i).get('hkc060');
	  		saveData3[j].hkc061=item3.data.itemAt(i).get('hkc061');
	  		saveData3[j].hkc062=item3.data.itemAt(i).get('hkc062');
	  		saveData3[j].aae019=item3.data.itemAt(i).get('aae019');
	  		saveData3[j].hkc333=item3.data.itemAt(i).get('hkc333');
	  		saveData3[j].hkc334=item3.data.itemAt(i).get('hkc334');
	  		hkc060=hkc060+item3.data.itemAt(i).get('hkc060')+";";
	  		hkc061=hkc061+item3.data.itemAt(i).get('hkc061')+";";
	  		hkc062=hkc062+item3.data.itemAt(i).get('hkc062')+";";
  			j++;	
 		}	
 		document.all.hkc059.value=j;
 		document.all.hkc060.value=hkc060;
 		document.all.hkc061.value=hkc061;
 		document.all.hkc062.value=hkc062;
 		if(parseInt(j)>0){
 		   var gridJsonStr3 = Ext.util.JSON.encode(saveData3);
        	document.all.hk12Data.value = gridJsonStr3;
 		}
 		
 		var hkc142=document.all.hkc142.value;
 		if(hkc142=='1'||hkc142=='2'){
	 		var hkc021=document.all.hkc021.value;
			if(hkc021==null||hkc021==""){
				alert("致贫原因不能为空！");
				return false;
			}
	 		
	 		document.all.aae008.value=document.all.aae008.value.replace(/\s/g,"");
	 		document.all.aae010.value=document.all.aae010.value.replace(/\s/g,"");
	 		document.all.hkc200.value=document.all.hkc200.value.replace(/\s/g,"");
	 		document.all.hkc301.value=document.all.hkc301.value.replace(/\s/g,"");
	 		
	 		var hkc009=document.all.hkc009.value;
	 		var hkc010=document.all.hkc010.value;
	 		var hkc012=document.all.hkc012.value;
	 		var aae008=document.all.aae008.value;
	 		var aae010=document.all.aae010.value;
	 		var hkc200=document.all.hkc200.value;
	 		var hkc301=document.all.hkc301.value;
	 		
	 		var hintMsg='';
	 		if(hkc009==null||hkc009==""){
	 			hintMsg=hintMsg+"申请类别为空;\n";
	 		}
	 		if(hkc142=="1"){
		 		if(hkc010==null||hkc010==""){
		 			hintMsg=hintMsg+"家庭类别为空;\n";
		 		}
		 		if(hkc012==null||hkc012==""){
		 			hintMsg=hintMsg+"低保类型为空;\n";
		 		}
	 		}
	 		if(aae008==null||aae008==""){
	 			hintMsg=hintMsg+"发放银行为空;\n";
	 		}
	 		if(aae010==null||aae010==""){
	 			hintMsg=hintMsg+"银行账号为空;\n";
	 		}
	 		if(hkc200==null||hkc200==""){
	 			hintMsg=hintMsg+"银行卡开户人姓名为空;\n";
	 		}
	 		if(hkc301==null||hkc301==""){
	 			hintMsg=hintMsg+"银行卡开户人姓名身份证为空;\n";
	 		}
	 		//!confirm(hintMsg+"继续操作点 “确定”")
	 		if(hintMsg!=null&&hintMsg!=''){
		      	alert(hintMsg+"请将以上信息补充完整!");
		      	return false;
		    }
 		}
 		if(hkc142=='8'){
 			var hkc505=document.all.hkc505.value;
	 		var hkc095=document.all.hkc095.value;
	 		var hkc176=document.all.hkc176.value;
	 		var hkc098=document.all.hkc098.value;
	 		var a = parseFloat(hkc095)-parseFloat(hkc505);
	 		if(a<=0){
	 			a=0;
	 		}
	 		if(a<hkc098){
	 			var b = hkc098-a;
	 			if(b<=60){
	 				b=60;
	 			}
	 			document.all.hkc096.value=Math.ceil(b*hkc176);
	 		}else{
	 			document.all.hkc096.value=0;
	 		}
 		}
	odin.submit(ApplyInfoModifyForm,saveSucc,saveFail);
}

function check(){
	var hkc502=document.all.hkc502.value;
	var hkc509=document.all.hkc509.value;
	var hkc504=document.all.hkc504.value;
	var hkc510=document.all.hkc510.value;
	var hkc176=document.all.hkc176.value;
	var hkc098=document.all.hkc098.value;
	var hkc095=document.all.hkc095.value;
	var hkc503= parseFloat(hkc510)+parseFloat(hkc502)+parseFloat(hkc504)-parseFloat(hkc509);
	document.all.hkc503.value = hkc503.toFixed(2);
	var hkc505 = hkc503/(hkc176*12)
	document.all.hkc505.value = hkc505.toFixed(2);
	hkc505 = document.all.hkc505.value;
	var a = parseFloat(hkc095)-parseFloat(hkc505);
	if(a<=0){
		a=0;
	}
	if(a<hkc098){
		var b = hkc098-a;
		if(b<=60){
			b=60;
		}
		document.all.hkc096.value=Math.ceil(b*hkc176);
	}else{
		document.all.hkc096.value=0;
	}
}

function saveSucc(response){
	alert("修改成功！");
	var hkc142=document.all.hkc142.value;
	if(hkc142!='5'){
		
			if(confirm("是否打印经济核对信息确认单？"+"\n"+"打印操作点 “确定”")){
				printSucc();
			}
		
	}
}

function printSucc(){
	var hkc001=document.all.hkc001.value;
	odin.billPrint("JX04010104",""," hkc001 "+hkc001,true);
	odin.reset();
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
//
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



function checkEnterCondition(){
	var aac001=document.all.aac001.value;
	hkc142_temp=document.all.hkc142.value;
	if(aac001==null || aac001==''){
		odin.setSelectValue("hkc142",'');
		alert("请先选择人员！");
		return;
	}
	var dtoa={};
	dtoa.hkc001=document.all.hkc001.value;
	dtoa.aac001=aac001;
//	dtoa.flag="";
	dtoa.hkc142=document.all.hkc142.value;
//	alert(odin.encode(dtoa));
	checkCondition(dtoa,checkConSucc,checkConFail);
}

function checkConSucc(response){
//	alert(odin.encode(response));
	conRes=response.data.conRes;
//	alert(conRes);
	if(conRes==''||conRes==null){
		changeReadOnly();
	}else{
		var newValue ='';
		var store = Ext.getCmp("hkc142_combo").store;
        var length = store.getCount();
        for(i=0;i<length;i++)
        {
            var rs = store.getAt(i);
            if(rs.get('key')==conRes)
            {
                newValue = rs.get('value');
                break;
            }
        }
		odin.setSelectValue("hkc142",'');
		alert("已存在核对类别为<"+newValue+">的申请且核对流程未结束!");
		return;
	}
}
function checkConFail(){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}

function upload(){
	try{
		var url = document.all.imanaddress.value+'CosImageUploadServlet';//影像上传响应url
		var param = document.all.acceptno.value;//受理号
	    param =param.substring(0,14);
		UploadFile(url,param,'listen()');//回调listen()
	}catch(e){
		alert(e);
	}
}

function openIman(){
	 showScanner();
}
   
function showScanner(){
	try{
		openScanner();
		//getImanNo1();
	 document.all.acceptno.value = "1";//用于判断是否有调用业务映像系统
	}catch(e){
		alert(e);
	}
}

function getImanNo1(){
	   var businessType = "H10011";
	   var hkc142 = document.all.hkc142.value;
	   var acceptno = document.all.acceptno.value;
	   if(acceptno == '1'){      //如果没有调用业务映像系统则为正常流程（后期控制低保等必须调用系统）
	   		getImanAcceptNo(businessType,getImanNoSuccess1,null);
	   }else{
	   	  save();
	   }
	  
   }

function getImanNoSuccess1(response){
	document.all.acceptno.value = response.data.return_acceptNO;
	document.all.imanaddress.value = response.data.return_ImanSYSADD;
	upload();
    save();
}


function listen(){
}




function Openiman(openiman,params,record,rowIndex){
	var opseno = record.data.opseno;
	
	var fla='业务影像';
	if(MDParam.param2!='H10011'){
		fla = ""
	}
	return "<a href='javascript:showimanDetail("+opseno+")'>"+fla+"</a>";
}    
function showimanDetail(opseno){
	var rs = window.showModalDialog(contextPath+"/pages/imagelist/ImageList.jsp?opseno="+opseno+"&aaa121='"+MDParam.param2+
			"'&flag=0&acceptno=0",null,"help:no;status:no;dialogWidth:37;dialogHeight:26");
}


