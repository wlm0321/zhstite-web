
function doSelect(hkc001){
	//document.all.aac004.value=record.aac004;
	//界面赋值基本信息
	//document.all.aac001.value=record.aac001;
	//document.all.aac003.value=record.aac003;
	//document.all.aac006.value=record.aac006;
	//document.all.aae135.value=record.aae135;
	
	checkPerson(hkc001,checkPersonSucc,checkPersonFail);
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
		alert(response.data.message);
		odin.reset()
		return;
	}
	
	odin.setSelectValue("hkc142",response.data.hkc142);
	
	if(response.data.hkc142=="8"){
		document.getElementById("yrjzc").style.display="";
		document.all.hkc505.value=response.data.hkc505;
	}
	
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
	var grid=Ext.getCmp("gridItem").store;
	var hkc2_list=new Array(response.data.hkc2Data.length);
	var hkc184=0;
	var hkc184_c=0;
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
  		if(response.data.hkc2Data[i].hkc029=="14"){//判断是否为事实无人抚养
    		if(response.data.hkc2Data[i].hkc073=="2"){//为城镇人员
    			hkc184_c=hkc184_c+1;
    		}
    		hkc184=hkc184+1;
	    }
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
    if(response.data.hkc142=="1"){
		document.all.hkc096.value="0";
	}else{
	    document.all.hkc096.value=response.data.hkc096;
	}
    document.all.hkc097.value=response.data.hkc097;
    document.all.hkc098.value=response.data.hkc098;
    document.all.hkc176.value=response.data.hkc176;
    document.all.hkc179.value=response.data.hkc179;
    document.all.hkc184.value=hkc184;
    document.all.hkc184_c.value=hkc184_c;
    document.all.hkc180.value=response.data.hkc180;
    document.all.hkc181.value=response.data.hkc181;
    document.all.hkc182.value=response.data.hkc182;
    document.all.hkc183.value=response.data.hkc183;
    
	document.all.aac004.value=response.data.aac004;
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	//赋值申请信息
	document.all.hkc001.value=response.data.hkc001;
	//赋值经办人
	document.all.hkc078.value=response.data.hkc078;
	document.all.hkc079.value=response.data.hkc079;
	//alert(response.data.aac001);
	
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
	if(hkc142!="8"){
		
	clcHKC096();//应享用求助金
	}
}

/**
 * 根据传入的人员内码删除其信息
 */
function doDeleteAtOnce(aac001){
	var grid=Ext.getCmp('gridItem').store;
    var data=grid.data;
    var count = data.length;
    for(var i=0;i<count;i++){
    	if(data.itemAt(i).get("aac001")==aac001){
    		grid.remove(data.itemAt(i));
    	}
	}
	changeHkc018();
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
	 		
	 		var hintMsg="";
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
	 		if(hintMsg!=null&&hintMsg!=""){
		      	alert(hintMsg+"请将以上信息补充完整!");
		      	return false;
		    }
 		}
 		
	odin.submit(DemocraticReviewForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("保存成功！");
	window.returnValue="ok";
	window.close();
}

function saveFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

function getEab009(){
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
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
function onchangehkc142(){
	var hkc142 = document.all.hkc142.value;	
	if(hkc142=='1'||hkc142=='2'){
		if(hkc142=='1'){
			odin.loadDataForSelectStore('hkc009','HKC009',"1",null,true);
			odin.setSelectValue("hkc009","");
			odin.setComboReadOnly("hkc010",false);
			odin.setComboReadOnly("hkc012",false);
		}
		if(hkc142=='2'){		
			odin.loadDataForSelectStore('hkc009','HKC009',"2",null,true);
			odin.setSelectValue("hkc009","");
			odin.setSelectValue("hkc010","");
			odin.setSelectValue("hkc012","");
			odin.setComboReadOnly("hkc010",true);
			odin.setComboReadOnly("hkc012",true);
		}
	}
}
function onchangehkc010(){
	var hkc142 = document.all.hkc142.value;	
	if(hkc142=='2'){
		alert("核对类型为低收入，不需要填写！")
		odin.setSelectValue("hkc010","");
		odin.setSelectValue("hkc012","");
	}
}
function doEdit(){
	calHome();
	clcHKC096();
}

function clcHKC096(){
	var hkc009=document.all.hkc009.value;//申请类别
	var hkc142=document.all.hkc142.value;//核对类别
	var hkc013=document.all.hkc013.value;//家庭户口
	var hkc176=document.all.hkc176.value;//享受待遇人数
	var hkc179=document.all.hkc179.value;//其中孤儿数
	var hkc184=document.all.hkc184.value;//其中事实无人抚养人数
	var hkc180=document.all.hkc180.value;//其中城镇人数
	var hkc181=document.all.hkc181.value;//其中农村人数
	var hkc097=document.all.hkc097.value;//其中重度残疾人数
	var hkc098=document.all.hkc098.value;//低保标准
	var hkc095=document.all.hkc095.value;//低保月人均收入
	var hkc505=document.all.hkc505.value;//低保月人均支出
	var hkc182=document.all.hkc182.value;//城镇低保标准
	var hkc183=document.all.hkc183.value;//农村低保标准
	var hkc179_c=document.all.hkc179_c.value;//城镇孤儿人数
	var hkc184_c=document.all.hkc184_c.value;//城镇事实无人抚养人数
	var hkc097_c=document.all.hkc097_c.value;//城镇重度残疾人数
	var hkc009=document.all.hkc009.value;//申请类别
	var bcje=0;//补差金额
	var hkc096=0;//家庭应发金额
	
	if(hkc009==null||hkc009==""||hkc009=="3"||hkc009=="4"){
		document.all.hkc096.value=0;
		return;
	}
	if(hkc176==null||hkc176==""||hkc176=="0"){
		document.all.hkc096.value=0;
		return;
	}
//	if(hkc095==null||hkc095==""||hkc095=="0"){
//		document.all.hkc096.value=0;
//		return;
//	}
	
	if(hkc009==null||hkc009=="3"||hkc009=="4"){//为边缘户申请。。。没有补足到60
		/**
		 * 低保待遇算法，（低保待遇标准-月人均收入）*（待遇享受人数-孤儿数-重度残疾人数）+孤儿数*60+重度参数人数*低保待遇标准
		 * 如果家庭户口选择为 混合家庭，则其中的低保标准参考人员的户口性质获取
		 */
//		 if(hkc013!=null&&hkc013=="3"){//为混合家庭
//		 	if(parseInt(hkc180)>0){//表示存在城镇人员
//		 		hkc096=//(parseFloat(hkc182)-parseFloat(hkc095))*(parseFloat(hkc180)-parseFloat(hkc179_c)-parseFloat(hkc097_c))
//		 		       // +parseFloat(hkc179_c)*60
//		 		        parseFloat(hkc097_c)*parseFloat(hkc182);
//		 	}
//		 	if(parseInt(hkc181)>0){//表示存在农村人员
//		 		hkc096=hkc096//+(parseFloat(hkc183)-parseFloat(hkc095))*(parseFloat(hkc181)-parseFloat(hkc179)+parseFloat(hkc179_c)-parseFloat(hkc097)+parseFloat(hkc097_c))
//		 		        //+(parseFloat(hkc179)-parseFloat(hkc179_c))*60
//		 		        +(parseFloat(hkc097)-parseFloat(hkc097_c))*parseFloat(hkc183);
//		 	}
//		 	
//		 }else{
//		 	
//		 	hkc096=//(parseFloat(hkc098)-parseFloat(hkc095))*(parseFloat(hkc176)-parseFloat(hkc179)-parseFloat(hkc097))
//		 	      // +parseFloat(hkc179)*60+
//		 	       parseFloat(hkc097)*parseFloat(hkc098);
//		 }
		hkc096 =0;
	}else{//为低保申请 需要有补足算法
	     if(hkc013!=null&&hkc013=="3"){//为混合家庭
	 	        if(parseInt(hkc180)>0){//表示存在城镇人员
		 		bcje=parseFloat(hkc182)-parseFloat(hkc095);//获取城镇补差金额
		 		if(bcje<60){//补差金额不到60的补足到60
		 			bcje=60;
		 		}
		 		hkc096=bcje*(parseFloat(hkc180)-parseFloat(hkc179_c)-parseFloat(hkc184_c))
		 		        +parseFloat(hkc179_c)*60+parseFloat(hkc184_c)*60;
	 	        }
			 	if(parseInt(hkc181)>0){//表示存在农村人员
			 		bcje=parseFloat(hkc183)-parseFloat(hkc095);//获取农村补差金额
			 		if(bcje<60){//补差金额不到60的补足到60
			 			bcje=60;
			 		}
			 		hkc096=hkc096+bcje*(parseFloat(hkc181)-parseFloat(hkc179)+parseFloat(hkc179_c)
			 				-parseFloat(hkc184)+parseFloat(hkc184_c))
			 		        +(parseFloat(hkc179)-parseFloat(hkc179_c))*60+(parseFloat(hkc184)-parseFloat(hkc184_c))*60;
			 	}
		 }else{//正常计算
		 	bcje=parseFloat(hkc098)-parseFloat(hkc095);//获取补差金额
	 		if(bcje<60){//补差金额不到60的补足到60
	 			bcje=60;
	 		}
		 	hkc096=bcje*(parseFloat(hkc176)-parseFloat(hkc179)-parseFloat(hkc184))
		 	       +parseFloat(hkc179)*60+parseFloat(hkc184)*60;
		 }
	 }
	
	
	 if(hkc096<0){
	 	hkc096=0;
	 }
	 if(hkc142=='8'){
	 	var jsr =parseFloat(hkc095)-parseFloat(hkc505);
	 	if(hkc098!=null&&hkc098!=""){
			if(jsr<=0){
				jsr=0;
			}
			var a = parseFloat(hkc098)-parseFloat(jsr);
			if(a<=0){
				a=0;
			}
			if(0<a&&a<=60){
				a=60;
			}
			hkc096 = a*hkc176;
	 	}
	 }
	 document.all.hkc096.value=Math.ceil(hkc096.toFixed(2));
}



