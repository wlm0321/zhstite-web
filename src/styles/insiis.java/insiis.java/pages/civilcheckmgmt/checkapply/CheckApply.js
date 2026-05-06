var hkc001='';
var hkc142_temp='';
var documpute=true;
var expbxbl=0.5;
var bxqx=15000;
var selectedRow=null; 
var canSave=false; 
var deleteData = new Array();
var nCheck=true;
var cNum=0;
var nAac001;
var nAac003;
var nEac001;
var nAae135; 


function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	odin.setSelectValue("aac004",record.aac004);
	checkPerson(aac001,checkPersonSucc,checkPersonFail);
	//proHdpc();
}

function doReset(){
	odin.reset();
}




function changeHkc009Value(){
	var aac001=document.all.aac001.value;
	if(aac001==""){
		alert("请先选择人员！");
		odin.setSelectValue("hkc009","");
		return;
	}
	var hkc009 = document.all.hkc009.value;
	//alert(hkc009);
	if(hkc009!=""){
		changeHkc009(hkc009,changeSucc,changeFail);
	}
}
function changeSucc(response){
	//Ext.getDom('hkc098').setText("ae1"); 

	document.all.hkc098.value=response.data.hkc098;
	//document.getElementById('hkc098').setLabel("sq");
	document.all.hkc182.value=response.data.hkc182;
	document.all.hkc183.value=response.data.hkc183;
	calHome();
}

function changeFail(response){
	odin.showErrorMessage(response);
}
//校验人员信息
function checkPersonSucc(response){
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	
//	//判断是否具有校验不通过的信息
//	if(response.data.message!=null&&response.data.message!=""){
//		odin.alert(response.data.message);
//		odin.reset();
//		return;
//	}
	//alert(response.data.aac001);
	
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac003.value=response.data.aac003;
	document.all.eac001.value=response.data.eac001;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	
	//odin.setSelectValue("aab301",response.data.aab301);
	getEab009();
	//odin.setSelectValue("eab009",response.data.eab009);
	getEab030();
	//odin.setSelectValue("eab030",response.data.eab030);
	
	var message=response.data.message;
	//alert(message);
	if(message!=null&&message!=""){
		if(confirm(message)){
			takeInfo(response.data.aac001,takeSucc,takeFail);
		}
	}
	
}

function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

function takeFail(response){
	odin.showErrorMessage(response);
}

function takeSucc(response){
	if(response.data==null){
		alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	
	//判断是否具有校验不通过的信息
	if(response.data.message!=null&&response.data.message!=""){
		alert(response.data.message);
		odin.reset();
		return;
	}
//	alert(response.data.aac001);
	
	//界面赋值基本信息
	if(response.data.aac001!=null&&response.data.aac001!=""){
		document.all.aac001.value=response.data.aac001;
	}
	if(response.data.aac004!=null&&response.data.aac004!=""){
		document.all.aac004.value=response.data.aac004;
	}
	if(response.data.aac003!=null&&response.data.aac003!=""){
		document.all.aac003.value=response.data.aac003;
	}
	if(response.data.aac006!=null&&response.data.aac006!=""){
		document.all.aac006.value=response.data.aac006;
	}
	if(response.data.aae135!=null&&response.data.aae135!=""){
		document.all.aae135.value=response.data.aae135;
	}
	if(response.data.aac003!=null&&response.data.aac003!=""){
		document.all.hkc070.value=response.data.aac003;
	}
	if(response.data.aae135!=null&&response.data.aae135!=""){
		document.all.hkc071.value=response.data.aae135;
	}
	if(response.data.hkc098!=null&&response.data.hkc098!=""){
		document.all.hkc098.value=response.data.hkc098;
	}
	if(response.data.aae006!=null&&response.data.aae006!=""){
		document.all.aae006.value=response.data.aae006;
	}
	
	if(response.data.aab301!=null&&response.data.aab301!=""){
		odin.setSelectValue("aab301",response.data.aab301);
		getEab009();
	}
	if(response.data.eab009!=null&&response.data.eab009!=""){
		odin.setSelectValue("eab009",response.data.eab009);
		getEab030();
	}
	if(response.data.eab030!=null&&response.data.eab030!=""){
		odin.setSelectValue("eab030",response.data.eab030);
	}
//	//赋值支付信息
//	odin.setSelectValue("aae008",response.data.aae008);
//	document.all.aae010.value=response.data.aae010;
	
	//有低保的人在一二类报销时显示银行信息
	document.all.hkc200.value=response.data.hkc200;
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.hkc301.value=response.data.hkc301;
	
	//赋值申请人基本信息
	document.all.hkc001.value=response.data.hkc001;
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
//	odin.setSelectValue("hkc187",response.data.hkc187);
		   		
//    document.all.hkc015.value=response.data.hkc021; //response.data.hkc021 致贫原因      
    document.all.hkc022.value=response.data.hkc022;     

	//赋值家庭成员信息
	var grid=Ext.getCmp("gridItem").store;
	var hk02_list=new Array(response.data.hk02Data.length);
//	alert(response.data.hk02Data.length);
	for(var i=0;i<response.data.hk02Data.length;i++){
		hk02_list[i]=new Ext.data.Record({});
		hk02_list[i].data.aac001=response.data.hk02Data[i].aac001;
  		hk02_list[i].data.hkc023=response.data.hk02Data[i].hkc023;
  		hk02_list[i].data.aae144=response.data.hk02Data[i].hkc072;
  		hk02_list[i].data.aac003=response.data.hk02Data[i].aac003;
  		//alert(response.data.hkc2Data[i]);
  		hk02_list[i].data.aae135=response.data.hk02Data[i].aae135;
  		hk02_list[i].data.age=response.data.hk02Data[i].age;
  		var aac006=response.data.hk02Data[i].aac006;
  		if(aac006!=""){
  			hk02_list[i].data.aac006=aac006.substring(0,4)+"-"+aac006.substring(4,6)+"-"+aac006.substring(6,8);
  		}
  		//alert(response.data.hkc2Data[i].aac006);
  		hk02_list[i].data.aac004=response.data.hk02Data[i].aac004;
  		hk02_list[i].data.hkc073=response.data.hk02Data[i].hkc073;
  		hk02_list[i].data.hkc026=response.data.hk02Data[i].hkc026;
  		hk02_list[i].data.hkc025=response.data.hk02Data[i].hkc025;
  		hk02_list[i].data.hkc027=response.data.hk02Data[i].hkc027;
  		hk02_list[i].data.hkc028=response.data.hk02Data[i].hkc028;
  		hk02_list[i].data.hkc029=response.data.hk02Data[i].hkc029;
  		hk02_list[i].data.aac011=response.data.hk02Data[i].aac011;
  		hk02_list[i].data.hkc030=response.data.hk02Data[i].hkc030;
  		hk02_list[i].data.hkc031=response.data.hk02Data[i].hkc031;
  		hk02_list[i].data.aae044=response.data.hk02Data[i].aae044;
  		hk02_list[i].data.hkc032=response.data.hk02Data[i].hkc032;
  		hk02_list[i].data.hkc033=response.data.hk02Data[i].hkc033;
  		hk02_list[i].data.eac149=response.data.hk02Data[i].eac149;
  		hk02_list[i].data.hkc034=response.data.hk02Data[i].hkc034;
  		hk02_list[i].data.hkc167=response.data.hk02Data[i].hkc167;
  		hk02_list[i].data.hkc168=response.data.hk02Data[i].hkc168;
  		hk02_list[i].data.aaa='<a href=javascript:doDelete('+response.data.hk02Data[i].aac001+');>删除</a>';
	}
	grid.removeAll();
	grid.add(hk02_list);
	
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
    
//    //赋值家庭收入汇总情况
//    //赋值村/社区审批意见
//    odin.setSelectValue("hkc090",response.data.hkc090); 
//    document.all.hkc091.value=response.data.hkc091;
//    document.all.hkc092.value=response.data.hkc092;
//    document.all.hkc093.value=response.data.hkc093;
//    document.all.hkc094.value=response.data.hkc094;
//    document.all.hkc095.value=response.data.hkc095;
//    document.all.hkc096.value=response.data.hkc096;
//    document.all.hkc097.value=response.data.hkc097;
//    document.all.hkc098.value=response.data.hkc098;
//    document.all.hkc176.value=response.data.hkc176;
//    document.all.hkc179.value=response.data.hkc179;
//    document.all.hkc180.value=response.data.hkc180;
//    document.all.hkc181.value=response.data.hkc181;
//    document.all.hkc182.value=response.data.hkc182;
//    document.all.hkc183.value=response.data.hkc183;
//	getTownPerson();
//    changeHkc013();

	calHome();
}

function save(response){
	//getImanNo1();
	var hkc093=document.all.hkc093.value;
	var gxzc = document.all.gxzc.value;
	var hkc098 = document.all.hkc098.value;
	var hkc176 = document.all.hkc176.value;
	var hkc142 = document.all.hkc142.value;
	if(hkc093==null||hkc093==""){
		document.all.hkc093.value=0;
	}
	if(gxzc==null||gxzc==""){
		document.all.gxzc.value=0;
	}
	if(hkc142=="8"){
		var jsrn = (parseFloat(hkc093)-parseFloat(gxzc))/12;
		var jsr = jsrn/hkc176;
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
			var b = a*hkc176;
			document.all.hkc096.value=Math.ceil(b);
		}
	}
	var expsum=document.all.expsum.value;
	var expsuma=document.all.expsuma.value;
	var expsumb=document.all.expsumb.value;
	var aac001=document.all.aac001.value;
	var hkc142=document.all.hkc142.value;
//	if(expsum=="0.00"){
//		alert(1);
//	}
//	if(expsuma=="0.00"){
//		alert(2);
//	}
//	if(expsumb=="0.00"){
//		alert(3);
//	}
//	alert("["+expsum+"]["+expsuma+"]["+expsumb+"]");
//	return;
	if(document.all.checktest.value = "1"){
		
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
	 		
	 		if(hkc142=='4'||hkc142=='8'){
				var jcbxbz=document.all.jcbxbz.value;
				if(jcbxbz==1){
					if(parseInt(j)<=0){
			 			alert("不存在家庭成员信息！")
			 			return false;
			 		}
				}else if(jcbxbz==0){
					null;
				}
			}else if(hkc142=='5'||hkc142=='10'){
				null;
			}else{
				if(parseInt(j)<=0){
		 			alert("不存在家庭成员信息！")
		 			return false;
		 		}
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
	 		if(hkc142=="5"){
	 			var sql = "select aac001 from hkc2 where hkc033 = '9' and (hkc305 = '1' or hkc305 is null) and aac001 = "+aac001;
				var params = {};
				params.querySQL = sql;
				params.sqlType = "SQL";
				var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
				var data = odin.ext.decode(req.responseText).data.totalCount; 
				var rCount=odin.encode(data);
				if(rCount>='1'){
					var item4=Ext.getCmp("gridexpb").store;
				}else{
					var item4=Ext.getCmp("gridexpa").store;
				}
		 		var saveData4 = new Array(); 
			 	j=0; 
		 		for(var i=0;i<item4.data.length;i++){ 
		  			saveData4[j]={};
		  			saveData4[j].checked=item4.data.itemAt(i).get('check');  
					saveData4[j].aac001=item4.data.itemAt(i).get('aac001');  
					saveData4[j].aaz001=item4.data.itemAt(i).get('aaz001');
					if(saveData4[j].aaz001==null || saveData4[j].aaz001==""){
						saveData4[j].aaz001=0;
					}
					saveData4[j].aac003=item4.data.itemAt(i).get('aac003');  
					saveData4[j].eac001=item4.data.itemAt(i).get('eac001');  
					saveData4[j].aae135=item4.data.itemAt(i).get('aae135');  
					saveData4[j].aab004=item4.data.itemAt(i).get('aab004');
					if(saveData4[j].aab004==null||saveData4[j].aab004==""){
						saveData4[j].aab004='0';
					}
					saveData4[j].aae044=item4.data.itemAt(i).get('aae044');
					if(saveData4[j].aae044==null||saveData4[j].aae044==""){
						saveData4[j].aae044='0';
					}
					saveData4[j].ekb065=item4.data.itemAt(i).get('ekb065');  
					saveData4[j].bxbl=item4.data.itemAt(i).get('bxbl');      
					saveData4[j].aaz308=item4.data.itemAt(i).get('aaz308');
					if(saveData4[j].aaz308==null||saveData4[j].aaz308==""){
						saveData4[j].aaz308=0;
					}
					saveData4[j].aaz216=item4.data.itemAt(i).get('aaz216');
					if(saveData4[j].aaz216==null||saveData4[j].aaz216==""){
						saveData4[j].aaz216=0;
					}
					saveData4[j].aae283=item4.data.itemAt(i).get('aae283');
					if(saveData4[j].aae283==null||saveData4[j].aae283==""){
						saveData4[j].aae283=0;
					}
					saveData4[j].aaz217=item4.data.itemAt(i).get('aaz217');
					if(saveData4[j].aaz217==null||saveData4[j].aaz217==""){
						saveData4[j].aaz217='0';
					}
					saveData4[j].expcla=item4.data.itemAt(i).get('expcla');   
					saveData4[j].akc194=item4.data.itemAt(i).get('akc194');  
		  			j++;	
				}	
		 		if(parseInt(j)>0){
			 		var gridJsonStr4 = Ext.util.JSON.encode(saveData4);
			      	document.all.acn67Data.value = gridJsonStr4;
		 		}
	 		}else if(hkc142=="10"){
	 			var sql = "select aac001 from hkm2 where aae100 = '1' and aae016 = '1' and aac001 = "+aac001;
				var params = {};
				params.querySQL = sql;
				params.sqlType = "SQL";
				var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
				var data = odin.ext.decode(req.responseText).data.totalCount; 
				var rCount=odin.encode(data);
				if(rCount>='1'){
					var item4=Ext.getCmp("gridexpb").store;
				}else{
					var item4=Ext.getCmp("gridexpa").store;
				}
		 		var saveData4 = new Array(); 
			 	j=0; 
		 		for(var i=0;i<item4.data.length;i++){ 
		  			saveData4[j]={};
		  			saveData4[j].checked=item4.data.itemAt(i).get('check');  
					saveData4[j].aac001=item4.data.itemAt(i).get('aac001');  
					saveData4[j].aaz001=item4.data.itemAt(i).get('aaz001');
					if(saveData4[j].aaz001==null || saveData4[j].aaz001==""){
						saveData4[j].aaz001=0;
					}
					saveData4[j].aac003=item4.data.itemAt(i).get('aac003');  
					saveData4[j].eac001=item4.data.itemAt(i).get('eac001');  
					saveData4[j].aae135=item4.data.itemAt(i).get('aae135');  
					saveData4[j].aab004=item4.data.itemAt(i).get('aab004');
					if(saveData4[j].aab004==null||saveData4[j].aab004==""){
						saveData4[j].aab004='0';
					}
					saveData4[j].aae044=item4.data.itemAt(i).get('aae044');
					if(saveData4[j].aae044==null||saveData4[j].aae044==""){
						saveData4[j].aae044='0';
					}
					saveData4[j].ekb065=item4.data.itemAt(i).get('ekb065');  
					saveData4[j].bxbl=item4.data.itemAt(i).get('bxbl');      
					saveData4[j].aaz308=item4.data.itemAt(i).get('aaz308');
					if(saveData4[j].aaz308==null||saveData4[j].aaz308==""){
						saveData4[j].aaz308=0;
					}
					saveData4[j].aaz216=item4.data.itemAt(i).get('aaz216');
					if(saveData4[j].aaz216==null||saveData4[j].aaz216==""){
						saveData4[j].aaz216=0;
					}
					saveData4[j].aae283=item4.data.itemAt(i).get('aae283');
					if(saveData4[j].aae283==null||saveData4[j].aae283==""){
						saveData4[j].aae283=0;
					}
					saveData4[j].aaz217=item4.data.itemAt(i).get('aaz217');
					if(saveData4[j].aaz217==null||saveData4[j].aaz217==""){
						saveData4[j].aaz217='0';
					}
					saveData4[j].expcla=item4.data.itemAt(i).get('expcla');   
					saveData4[j].akc194=item4.data.itemAt(i).get('akc194');  
		  			j++;	
				}	
		 		if(parseInt(j)>0){
			 		var gridJsonStr4 = Ext.util.JSON.encode(saveData4);
			      	document.all.acn67Data.value = gridJsonStr4;
		 		}
	 		}else if(hkc142=="8"){
	 			var item4=Ext.getCmp("gridexpC").store;
		 		var saveData4 = new Array(); 
			 	j=0; 
		 		for(var i=0;i<item4.data.length;i++){  
		  			saveData4[j]={};
		  			saveData4[j].checked=item4.data.itemAt(i).get('check');
					saveData4[j].aac001=item4.data.itemAt(i).get('aac001');
					saveData4[j].aaz001=item4.data.itemAt(i).get('aaz001');
					saveData4[j].aac003=item4.data.itemAt(i).get('aac003');
					saveData4[j].eac001=item4.data.itemAt(i).get('eac001');
					saveData4[j].aae135=item4.data.itemAt(i).get('aae135');
					saveData4[j].aab004=item4.data.itemAt(i).get('aab004');
					saveData4[j].aae044=item4.data.itemAt(i).get('aae044');
					saveData4[j].ekb065=item4.data.itemAt(i).get('ekb065');
					saveData4[j].aaz308=item4.data.itemAt(i).get('aaz308');
					saveData4[j].aaz216=item4.data.itemAt(i).get('aaz216');
					saveData4[j].aae283=item4.data.itemAt(i).get('aae283');
					saveData4[j].aaz217=item4.data.itemAt(i).get('aaz217');
					saveData4[j].expcla=item4.data.itemAt(i).get('expcla');
					saveData4[j].akc194=item4.data.itemAt(i).get('akc194');
		
		  			j++;	
		 		}	
		 		if(parseInt(j)>0){
		 		   var gridJsonStr4 = Ext.util.JSON.encode(saveData4);
		        	document.all.acn67Data.value = gridJsonStr4;
		 		}
	 		}else{
		 		var item4=Ext.getCmp("gridexp").store;
		 		var saveData4 = new Array(); 
			 	j=0; 
		 		for(var i=0;i<item4.data.length;i++){  
		  			saveData4[j]={};
		  			saveData4[j].checked=item4.data.itemAt(i).get('check');
					saveData4[j].aac001=item4.data.itemAt(i).get('aac001');
					saveData4[j].aaz001=item4.data.itemAt(i).get('aaz001');
					saveData4[j].aac003=item4.data.itemAt(i).get('aac003');
					saveData4[j].eac001=item4.data.itemAt(i).get('eac001');
					saveData4[j].aae135=item4.data.itemAt(i).get('aae135');
					saveData4[j].aab004=item4.data.itemAt(i).get('aab004');
					saveData4[j].aae044=item4.data.itemAt(i).get('aae044');
					saveData4[j].ekb065=item4.data.itemAt(i).get('ekb065');
					saveData4[j].aaz308=item4.data.itemAt(i).get('aaz308');
					saveData4[j].aaz216=item4.data.itemAt(i).get('aaz216');
					saveData4[j].aae283=item4.data.itemAt(i).get('aae283');
					saveData4[j].aaz217=item4.data.itemAt(i).get('aaz217');
					saveData4[j].expcla=item4.data.itemAt(i).get('expcla');
					saveData4[j].akc194=item4.data.itemAt(i).get('akc194');
		
		  			j++;	
		 		}	
		 		if(parseInt(j)>0){
		 		   var gridJsonStr4 = Ext.util.JSON.encode(saveData4);
		        	document.all.acn67Data.value = gridJsonStr4;
		 		}
	 		}
	 		
	 		if(hkc142=='4'||hkc142=='8'){
	 			
	 			if(expsum=="0.00"){
	 				alert("报销金额不能为0！");
					return false;
	 			}
	 		}
	 		
	 		if(hkc142=='5'||hkc142=='10'){
	 			
	 			if(expsuma=="0.00"&&expsumb=="0.00"){
	 				alert("报销金额不能为0！");
					return false;
	 			}
	 		}
	 		
	 		if(hkc142=='6'){
	 			var aae008=document.all.aae008.value;
		 		var aae010=document.all.aae010.value;
		 		var hkc200=document.all.hkc200.value;
		 		var hkc301=document.all.hkc301.value;
	 			if(aae008==null||aae008==""){
		 			hintMsg="发放银行为空;\n";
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
	 		
	 		if(hkc142=='1'||hkc142=='2'||hkc142=='4'||hkc142=='5'||hkc142=='8'||hkc142=='10'){
		 		var hkc021=document.all.hkc021.value;
		 		if(hkc142=='1'||hkc142=='2'){
		 			if(hkc021==null||hkc021==""){
						alert("致贫原因不能为空！");
						return false;
					}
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
		 		var hkc700=document.all.hkc700.value;
		 		var hkc701=document.all.hkc701.value;
		 		var hkc702=document.all.hkc702.value;
		 		

		 		var hintMsg="";
		 		if(hkc142=='1'){
					var hkc187=document.all.hkc187.value;
					if(hkc187==null||hkc187==""){
						hintMsg=hintMsg+"是否集中供养为空;\n";
					}
				}
				if(hkc142=='1'||hkc142=='2'||hkc142=='8'){
			 		if(hkc009==null||hkc009==""){
			 			hintMsg=hintMsg+"申请类别为空;\n";
			 		}
				}
		 		if(hkc142=="1"){
			 		if(hkc010==null||hkc010==""){
			 			hintMsg=hintMsg+"家庭类别为空;\n";
			 		}
			 		if(hkc012==null||hkc012==""){
			 			hintMsg=hintMsg+"低保类型为空;\n";
			 		}
			 		if(hkc700==null||hkc700==""){
			 			hintMsg=hintMsg+"水表号为空;\n";
			 		}
			 		if(hkc701==null||hkc701==""){
			 			hintMsg=hintMsg+"水表户主姓名为空;\n";
			 		}
			 		if(hkc702==null||hkc702==""){
			 			hintMsg=hintMsg+"水表户主身份证为空;\n";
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
		 		if(hintMsg!=null&&hintMsg!=""){
			      	alert(hintMsg+"请将以上信息补充完整!");
			      	return false;
			    }
	 		}
	 		if(documpute==true){
	 			odin.submit(CheckApplyForm,saveSucc,saveFail);
	 			documpute=false;
	 		}else{
	 			odin.alert("已点过保存,不能多次保存,\n请在确保业务正确的情况下再次尝试!");
	 			changedocumpute();
	 		}
	}else{
		alert("更改查询日期后，请按查询");
	}
}

function saveSucc(response){
	hkc001=response.data;
	document.all.hkc001.value=hkc001;
	alert("保存成功！");
	var hkc142=document.all.hkc142.value;
	if(hkc142=="4"){
		var aae030a=document.all.aae030a.value.replace(/-/g,"");
		var aae031a=document.all.aae031a.value.replace(/-/g,"");
		var ake010e=document.all.ake010E.value.replace(/-/g,"");
		var ake010s=document.all.ake010S.value.replace(/-/g,"");
		if(aae030a > ake010e || aae031a < ake010s){
			if(confirm("是否打印经济核对信息确认单？"+"\n"+"打印操作点 “确定”")){
				printSucc();
			}else{
			}
		}else if(aae030a==ake010s && aae031a==ake010e){
		}
	}else if(hkc142=='8'){
		var aae030a=document.all.aae030a.value.replace(/-/g,"");
		var aae031a=document.all.aae031a.value.replace(/-/g,"");
		var ake010e=document.all.ake010E.value.replace(/-/g,"");
		var ake010s=document.all.ake010S.value.replace(/-/g,"");
		if(aae030a > ake010e || aae031a < ake010s){
			if(confirm("是否打印经济核对信息确认单？"+"\n"+"打印操作点 “确定”")){
				printSucc1();
			}else{
			}
		}else if(aae030a==ake010s && aae031a==ake010e){
		}
	}else if(hkc142=="5"||hkc142=='10'){
	}else{
		if(confirm("是否打印经济核对信息确认单？"+"\n"+"打印操作点 “确定”")){
				printSucc();
			}else{
			}
	}
	odin.reset();
}

function printSucc(){
	var hkc142=document.all.hkc142.value;
	if(hkc142 == '1'||hkc142 == '2'){
		odin.billPrint("JX04010114",""," hkc001 "+hkc001,true);
	}else{
		odin.billPrint("JX04010104",""," hkc001 "+hkc001,true);
	}
	odin.reset();
}

function printSucc1(){
//	var hkc001=document.all.hkc001.value;
	odin.billPrint("JX04010101",""," hkc001 "+hkc001,true);
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}

function checkEnterCondition(response){
	
	var aac001=document.all.aac001.value;
	var bxyxqBZ=document.all.bxyxqBZ.value;
	var checktest=document.all.checktest.value;
//	alert(document.all.bxyxqBZ.value);
	hkc142_temp=document.all.hkc142.value;
	if(aac001==null || aac001==''){
		odin.setSelectValue("hkc142",'');
		alert("请先选择人员！");
		return;
	}
	if(hkc142_temp=='1'||hkc142_temp=='2'){
		odin.setSelectValue("hkc090",6);
	}else{
		odin.setSelectValue("hkc090",12);
	}
	if(hkc142_temp!='1'){
		document.getElementById("shuibiao").style.display="none";
	}
	if(hkc142_temp=='1'){
		document.getElementById("shuibiao").style.display="";
	}
	if(hkc142_temp=='6'){
		document.getElementById("civil_payinfo").style.display="";
	}
	if(hkc142_temp=='5'){
		var sql = "select aac001 from hkc2 where hkc033 = '9' and (hkc305 = '1' or hkc305 is null) and aac001 = "+aac001;
		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
		var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		var data = odin.ext.decode(req.responseText).data.totalCount; 
		var rCount=odin.encode(data);
		if(rCount>='1'){
			document.getElementById("grid5_s").style.display="";
			document.getElementById("grid5").style.display="";//
			document.getElementById("grid3_s").style.display="none";
			document.getElementById("grid3").style.display="none";//
			document.getElementById("grid6_s").style.display="none";
			document.getElementById("grid6").style.display="none";//
			document.getElementById("grid4_s").style.display="none";
			document.getElementById("grid4").style.display="none";//
		}else{
			document.getElementById("grid4_s").style.display="";
			document.getElementById("grid4").style.display="";//
			document.getElementById("grid3_s").style.display="none";
			document.getElementById("grid3").style.display="none";//
			document.getElementById("grid6_s").style.display="none";
			document.getElementById("grid6").style.display="none";//
			document.getElementById("grid5_s").style.display="none";
			document.getElementById("grid5").style.display="none";//
//		    takeInfo(aac001,takeSucc,takeFail);
		}
	}
	if(hkc142_temp=='10'){
		var sql = "select aac001 from hkm2 where aae100 = '1' and aae016 = '1' and aac001 =  "+aac001;
		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
		var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		var data = odin.ext.decode(req.responseText).data.totalCount; 
		var rCount=odin.encode(data);
		if(rCount>='1'){
			document.getElementById("grid5_s").style.display="";
			document.getElementById("grid5").style.display="";//
			document.getElementById("grid3_s").style.display="none";
			document.getElementById("grid3").style.display="none";//
			document.getElementById("grid6_s").style.display="none";
			document.getElementById("grid6").style.display="none";//
			document.getElementById("grid4_s").style.display="none";
			document.getElementById("grid4").style.display="none";//
		}else{
			alert("该人员没有有效的罕见病登记信息！！");
		}
	}
	if(hkc142_temp=='4'){
		document.getElementById("grid3_s").style.display="";
		document.getElementById("grid3").style.display="";//
		document.getElementById("grid6_s").style.display="none";
		document.getElementById("grid6").style.display="none";//
		document.getElementById("grid4_s").style.display="none";
		document.getElementById("grid4").style.display="none";//
		document.getElementById("grid5_s").style.display="none";
		document.getElementById("grid5").style.display="none";//
		document.getElementById('civil_payinfo').style.display = "";
		document.getElementById('civil_applyinfo').style.display = "none";
//		document.getElementById("civil_payinfo123").style.display="none";
		setDate();
		var ake010S=document.all.ake010S.value.replace(/-/g,"");
		var ake010E=document.all.ake010E.value.replace(/-/g,"");	
		var dto={};
		dto.aac001=aac001;
		dto.ake010S=ake010S;
		dto.ake010E=ake010E;
		dto.bxyxqBZ=bxyxqBZ;
		dto.hkc142=hkc142_temp;
//		alert(odin.encode(dto));
		takeMedExpenses(dto,takeMedExpSucc,takeMedExpFail);
		var jcbxbz=document.all.jcbxbz.value;
		if(jcbxbz==1){
			//if(parseInt(j)<=0){
	 			alert("不存在家庭成员信息！")
	 			return false;
	 		//}
		}else if(jcbxbz==0){
			null;
		}
	}else if(hkc142_temp=='8'){
		document.getElementById("grid6_s").style.display="";
		document.getElementById("grid6").style.display="";//
		document.getElementById("grid3_s").style.display="none";
		document.getElementById("grid3").style.display="none";//
		document.getElementById("grid4_s").style.display="none";
		document.getElementById("grid4").style.display="none";//
		document.getElementById("grid5_s").style.display="none";
		document.getElementById("grid5").style.display="none";//
		document.getElementById('civil_payinfo').style.display = "";
		document.getElementById('civil_applyinfo').style.display = "";
//		document.getElementById("civil_payinfo123").style.display="none";
		
		setDateC();
		var ake010SC=document.all.ake010SC.value.replace(/-/g,"");
		var ake010EC=document.all.ake010EC.value.replace(/-/g,"");	
		var dto={};
		dto.aac001=aac001;
		dto.ake010S=ake010SC;
		dto.ake010E=ake010EC;
		dto.bxyxqBZ=bxyxqBZ;
		dto.hkc142=hkc142_temp;
//		alert(odin.encode(dto));
		takeMedExpenses(dto,takeMedExpSucc,takeMedExpFail);
		var jcbxbzC=document.all.jcbxbzC.value;
		
	}else{
		document.getElementById("grid3_s").style.display="none";
		document.getElementById("grid3").style.display="none";
		document.getElementById("grid6_s").style.display="none";
		document.getElementById("grid6").style.display="none";
		document.getElementById("grid4_s").style.display="none";
		document.getElementById("grid4").style.display="none";
		document.getElementById("grid5_s").style.display="none";
		document.getElementById("grid5").style.display="none";//
	}
	var dto={};
	dto.hkc001=document.all.hkc001.value;
	dto.aac001=aac001;
	dto.flag=null;
	dto.hkc142=document.all.hkc142.value;
//	alert(odin.encode(dto));
	checkCondition(dto,checkConSucc,checkConFail);
}

function checkConSucc(response){
//	alert(odin.encode(response));
	conRes=response.data.conRes;
	//alert(conRes);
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
//		alert(odin.setSelectValue("hkc142",'4'));
		alert("已存在核对类别为<"+newValue+">的申请,\n且流程未结束!");
//		odin.reset();
//		return;
	}
	changeDisplay();
}
function checkConFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}


//------------------------------------------
//核对类型是医疗救助
function checksumall(gridname,dateIndex){
	var expsum=0;
	var hkc142=document.all.hkc142.value;
	var data=Ext.getCmp(gridname).store.data;
	if(data.itemAt(0).get('check')==true){
		for(var i=0;i<data.length;i++){
			if(data.itemAt(i).get('expcla')=='1'){
				data.itemAt(i).set('check',false);
			}else{
				if(data.itemAt(i).get('check')==true){
//					expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
					var bxbl=data.itemAt(i).get('bxbl');
					if(hkc142=='4'||hkc142=='8'){
						var jcbxbz=document.all.jcbxbz.value;
						if(jcbxbz==1){
							expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
						}else if(jcbxbz==0){
							expsum=accAdd(expsum,(data.itemAt(i).get('ekb065'))*expbxbl);
						}
					}else if(hkc142=='5'||hkc142=='10'){
						if(bxbl){
							expsum=accAdd(expsum,data.itemAt(i).get('ekb065')*bxbl);
						}
					}else{
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
					}
				}
			}
		}
		if(hkc142=='4'||hkc142=='8'){
			if(jcbxbz==1){
				if(expsum>bxqx){
					expsum=(expsum-bxqx)*expbxbl;
				}else{
					expsum = '0.0';
				}
			}
		}
	}
	document.all.expsum.value=expsum.toFixed(2);
	document.all.expsuma.value=expsum.toFixed(2);
	changeColor();
}

function checksumallC(gridname,dateIndex){
	var expsumC=0;
	var expsum=0;
	var expsum1=0;
	var hkc142=document.all.hkc142.value;
	var gxzc=document.all.gxzc.value;
	var jxxf=document.all.jxxf.value;
	var qtylje=document.all.qtylje.value;
	var tsyyfy=document.all.tsyyfy.value;
	var data=Ext.getCmp(gridname).store.data;
	if(data.itemAt(0).get('check')==true){
		for(var i=0;i<data.length;i++){
			
				if(data.itemAt(i).get('check')==true){
//					expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
					
					if(hkc142=='8'){
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
						expsum1=accAdd(expsum1,data.itemAt(i).get('ekb066'));
						expsumC = expsum + expsum1;
					}
				
			}
		}
		
	}
		gxzc = parseFloat(expsumC)+parseFloat(jxxf)+parseFloat(tsyyfy)-parseFloat(qtylje)
		document.all.expsumC.value=expsumC.toFixed(2);
		document.all.gxzc.value=gxzc.toFixed(2);
	changeColor();
}


function checksum(row,col,data,gridname){
//	alert(Ext.encode(data));
	var expsum=0;
	var hkc142=document.all.hkc142.value;
	var data=Ext.getCmp(gridname).store.data;
	var check=data.itemAt(row).get('check');
	var expcla=data.itemAt(row).get('expcla');
	var ekb065=data.itemAt(row).get('ekb065');
	if(expcla=='1'){
		odin.alert("该费用已报销!");
		data.itemAt(row).set('check',false);
	}else{
		for(var i=0;i<data.length;i++){
			if(data.itemAt(i).get('check')==true){
//				expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
				var bxbl=data.itemAt(i).get('bxbl');
				if(hkc142=='4'||hkc142=='8'){
					var jcbxbz=document.all.jcbxbz.value;
					if(jcbxbz==1){
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
					}else if(jcbxbz==0){
						expsum=accAdd(expsum,(data.itemAt(i).get('ekb065'))*expbxbl);
					}
				}else if(hkc142=='5'||hkc142=='10'){
					if(bxbl){
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065')*bxbl);
					}
				}else{
					expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
				}
			}
		}
		if(hkc142=='4'||hkc142=='8'){
			if(jcbxbz==1){
				if(expsum>bxqx){
					expsum=(expsum-bxqx)*expbxbl;
				}else{
					expsum = '0.0';
				}
			}
		}
		document.all.expsum.value=expsum.toFixed(2);
		document.all.expsuma.value=expsum.toFixed(2);
	}
	changeColor();
}

function checksumC(row,col,data,gridname){
//	alert(Ext.encode(data));
	var expsumC=0;
	var expsum=0;
	var expsum1 = 0;
	var hkc142=document.all.hkc142.value;
	var gxzc=document.all.gxzc.value;
	var jxxf=document.all.jxxf.value;
	var qtylje=document.all.qtylje.value;
	var tsyyfy=document.all.tsyyfy.value;
	var data=Ext.getCmp(gridname).store.data;
	var check=data.itemAt(row).get('check');
	var expcla=data.itemAt(row).get('expcla');
	var ekb065=data.itemAt(row).get('ekb065');
	var ekb066=data.itemAt(row).get('ekb066');
	
	for(var i=0;i<data.length;i++){
		if(data.itemAt(i).get('check')==true){
//				expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
			if(hkc142=='8'){
				expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
				expsum1=accAdd(expsum1,data.itemAt(i).get('ekb066'));
				expsumC = expsum + expsum1;
			}
		}
	}
		gxzc = parseFloat(expsumC)+parseFloat(jxxf)+parseFloat(tsyyfy)-parseFloat(qtylje)
		document.all.expsumC.value=expsumC.toFixed(2);
		document.all.gxzc.value=gxzc.toFixed(2);
		//document.all.expsuma.value=expsum.toFixed(2);
	
	changeColor();
}


function screeningSumRender(v,params){
//	alert(Ext.encode(v)+"=="+Ext.encode(params));
	var How=2;
	var Dight=v;
	Dight = Math.round(Dight * Math.pow(10, How)) / Math.pow(10, How);
	expsum=Dight;
	return Dight;
}
function OnchangeForQuery(){
	var aac001=document.all.aac001.value;
	var ake010S=document.all.ake010S.value.replace(/-/g,"");
	var ake010E=document.all.ake010E.value.replace(/-/g,"");
	var bxyxqBZ=document.all.bxyxqBZ.value;
	var checktest=document.all.checktest.value;
	var hkc142=document.all.hkc142.value;
	var dto={};
	dto.aac001=aac001;
	dto.ake010S=ake010S;
	dto.ake010E=ake010E;
	dto.bxyxqBZ=bxyxqBZ;
	dto.hkc142=hkc142;
	takeMedExpenses(dto,takeMedExpSucc,null);
}
function OnchangeForQueryC(){
	var aac001=document.all.aac001.value;
	var ake010SC=document.all.ake010SC.value.replace(/-/g,"");
	var ake010EC=document.all.ake010EC.value.replace(/-/g,"");
	var bxyxqBZ=document.all.bxyxqBZ.value;
	var checktest=document.all.checktest.value;
	var hkc142=document.all.hkc142.value;
	var dto={};
	dto.aac001=aac001;
	dto.ake010S=ake010SC;
	dto.ake010E=ake010EC;
	dto.bxyxqBZ=bxyxqBZ;
	dto.hkc142=hkc142;
	jttakeMedExpenses(dto,takeMedExpSucc,null);
}

function OnchangeForQueryA(){
	var aac001=document.all.aac001.value;
	var ake010ST=document.all.ake010ST.value.replace(/-/g,"");
	var ake010ET=document.all.ake010ET.value.replace(/-/g,"");
	var hkc142=document.all.hkc142.value;
	var dto={};
	dto.aac001=aac001;
	dto.ake010ST=ake010ST;
	dto.ake010ET=ake010ET;
	dto.hkc142=hkc142;
	takeMedExpenses(dto,takeMedExpSucc,null);
}
function takeMedExpFail(response){
	
}


function chaxun(){
	var item4=Ext.getCmp("gridItem").store.data;
	var jtaac001 = {}; 
	var a = "a";
	//var check=item4.itemAt(0).get('aac001');
	//alert(check);
	for(var i=0;i<item4.length;i++){
		var check=item4.itemAt(i).get('aac001');			
		a=a+check+"a";
	}
	var aac001=document.all.aac001.value;
	var ake010SC=document.all.ake010SC.value.replace(/-/g,"");
	var ake010EC=document.all.ake010EC.value.replace(/-/g,"");
	var bxyxqBZ=document.all.bxyxqBZ.value;
	var hkc142=document.all.hkc142.value;
	var dto={};
	dto.aac001=aac001;
	dto.jtaac001=a;
	dto.ake010S=ake010SC;
	dto.ake010E=ake010EC;
	dto.bxyxqBZ=bxyxqBZ;
	dto.hkc142=hkc142;
	jttakeMedExpenses(dto,takeMedExpSucc,null);
}

function takeMedExpSucc(response){
	//赋值结算费用明细
	if(document.all.hkc142.value=="4"){
		var a = response.data.ake010S.toString();
		var b = response.data.ake010E.toString();
		document.all.ake010S.value =a.substr(0,4)+"-"+a.substr(4,2)+"-"+a.substr(6,2);
		document.all.ake010E.value =b.substr(0,4)+"-"+b.substr(4,2)+"-"+b.substr(6,2);
	}
	if(document.all.hkc142.value=="8"){
		var a = response.data.ake010S.toString();
		var b = response.data.ake010E.toString();
		document.all.ake010SC.value =a.substr(0,4)+"-"+a.substr(4,2)+"-"+a.substr(6,2);
		document.all.ake010EC.value =b.substr(0,4)+"-"+b.substr(4,2)+"-"+b.substr(6,2);
	}
	if(document.all.ake010S.value =="0--" ||document.all.ake010SC.value =="0--" || document.all.aae030a.value=="0"){
//		setDate();
		document.all.aae030a.value ="无";
		document.all.aae031a.value ="无";
		document.all.bxzq.value="无";
		document.all.bxzqC.value="无";
	}else{
		document.all.aae030a.value =response.data.aae030a;
		document.all.aae031a.value =response.data.aae031a;
		if(document.all.aae030a.value=="0" || document.all.aae030a.value==0){
			document.all.bxzq.value="无";
			document.all.bxzqC.value="无";
		}else{
			document.all.bxzq.value=response.data.aae030a+"~"+response.data.aae031a;
			document.all.bxzqC.value=response.data.aae030a+"~"+response.data.aae031a;
		}
	}
	var hkc142 = document.all.hkc142.value;
	var expsum=0;
	var expsum1=0;
	var expsuma=0;
	var expsumb=0;
	if(hkc142=="5"||hkc142=='10'){
		var grid=Ext.getCmp("gridexpa").store;
		var exp_list=new Array(response.data.expData.length);
		//alert(exp_list);
		for(var i=0;i<response.data.expData.length;i++){
			exp_list[i]=new Ext.data.Record({});
			var expcla=response.data.expData[i].expcla;;
			if(expcla=='0'||expcla=='3'){
				exp_list[i].data.check=true;
			}else if(expcla=='1'||expcla=='2'||expcla=='3'){
				exp_list[i].data.check=false;
			}else{
				exp_list[i].data.check=true;
			}
			exp_list[i].data.aac001=response.data.expData[i].aac001;
			exp_list[i].data.aaz001=response.data.expData[i].aaz001;
	  		exp_list[i].data.aac003=response.data.expData[i].aac003;
	  		exp_list[i].data.eac001=response.data.expData[i].eac001;
	  		exp_list[i].data.aae135=response.data.expData[i].aae135;
	  		exp_list[i].data.aab004=response.data.expData[i].aab004;
	  		
	  		exp_list[i].data.aae044=response.data.expData[i].aae044
	  		var ekb065=response.data.expData[i].ekb065;
	  		exp_list[i].data.ekb065=ekb065;
	  		var bxbl=response.data.expData[i].bxbl;
  			exp_list[i].data.bxbl=bxbl;
	  		exp_list[i].data.aaz308=response.data.expData[i].aaz308;
	  		exp_list[i].data.aaz216=response.data.expData[i].aaz216;
	  		exp_list[i].data.aae283=response.data.expData[i].aae283;
	  		exp_list[i].data.aaz217=response.data.expData[i].aaz217;
	  		exp_list[i].data.expcla=expcla;
	  		exp_list[i].data.akc194=response.data.expData[i].akc194;
	//  		exp_list[i].data.bxyxqBZ=expcla;
	  		if(exp_list[i].data.check){
	  			expsuma=accAdd(expsuma,ekb065);
	  		}
		}
		if(expsuma){
			expsuma=0;
		}
		grid.removeAll();
		grid.add(exp_list);
		document.all.expsuma.value=expsuma.toFixed(2);
		document.all.hkc001.value=response.data.hkc001;
		var ekb007 = response.data.ekb007.toFixed(2);
		document.all.yjzfy.value=ekb007;
		document.all.bxyxqBZ.value=response.data.bxyxqBZ;
		document.all.checktest.value="0";
	//	document.all.hkc001.value=response.data.hkc001;
	//	document.all.hkc001.value=response.data.hkc001;
	//	document.all.hkc001.value=response.data.hkc001;
		odin.setSelectValue("jcbxbz",'0');
		changeColor();
	}else if(hkc142=="8"){
		//document.getElementById("jxxf1").style.display="";
		//document.getElementById("jxxf2").style.display="";
		//document.getElementById("qtyl").style.display="";
		//document.getElementById("qtyl1").style.display="";
		//document.getElementById("gxzc1").style.display="";
		 document.all.tsyyfy.value=0;
		  document.all.jxxf.value=0;
		  var hkc009 = 2;
	//alert(hkc009);
	if(hkc009!=""){
		changeHkc009(hkc009,changeSucc,changeFail);
	}
		var grid=Ext.getCmp("gridexpC").store;
		var exp_list=new Array(response.data.expData.length);
		//alert(exp_list);
		for(var i=0;i<response.data.expData.length;i++){
			exp_list[i]=new Ext.data.Record({});
			var expcla=response.data.expData[i].expcla;;
			if(expcla=='0'||expcla=='3'){
				exp_list[i].data.check=true;
			}else if(expcla=='1'||expcla=='2' ||expcla=='3'){
				exp_list[i].data.check=true;
			}else{
				exp_list[i].data.check=true;
			}
			if(expcla=='1'){
				exp_list[i].data.yljz = "是";
			}else{
				exp_list[i].data.yljz = "否";
			}
			exp_list[i].data.aac001=response.data.expData[i].aac001;
			exp_list[i].data.aaz001=response.data.expData[i].aaz001;
	  		exp_list[i].data.aac003=response.data.expData[i].aac003;
	  		exp_list[i].data.eac001=response.data.expData[i].eac001;
	  		exp_list[i].data.aae135=response.data.expData[i].aae135;
	  		exp_list[i].data.aab004=response.data.expData[i].aab004;
	  		
	  		exp_list[i].data.aae044=response.data.expData[i].aae044
	  		var ekb065=response.data.expData[i].ekb065;
	  		var ekb066=response.data.expData[i].ekb066;
	  		exp_list[i].data.ekb065=ekb065;
	  		exp_list[i].data.ekb066=ekb066;
	  		exp_list[i].data.aaz308=response.data.expData[i].aaz308;
	  		exp_list[i].data.aaz216=response.data.expData[i].aaz216;
	  		exp_list[i].data.aae283=response.data.expData[i].aae283;
	  		exp_list[i].data.aaz217=response.data.expData[i].aaz217;
	  		exp_list[i].data.expcla=expcla;
	  		exp_list[i].data.akc194=response.data.expData[i].akc194;
	//  		exp_list[i].data.bxyxqBZ=expcla;
	  		if(exp_list[i].data.check){
	  			expsum=accAdd(expsum,ekb065);
	  		}if(exp_list[i].data.check){
	  			expsum1=accAdd(expsum1,ekb066);
	  		}
		}
		grid.removeAll();
		grid.add(exp_list);
		document.all.expsum1.value=expsum;
		document.all.expsum2.value=expsum1;
		var expsum2=expsum1+expsum;
		document.all.expsumC.value=expsum2.toFixed(2);
		var jxxf = document.all.jxxf.value;
		var jxxf1=parseFloat(jxxf)+parseFloat(expsum2);
		document.all.gxzc.value=jxxf1.toFixed(2);
		if(document.all.tsyyfy.value!=null){
			var tsyyf = document.all.tsyyfy.value;
			var tsyyf1=parseFloat(tsyyf)+parseFloat(jxxf1);
			document.all.gxzc.value=tsyyf1.toFixed(2);
		}
		document.all.hkc200.value=response.data.hkc200;
//		document.all.aae008.value=response.data.aae008;
		odin.setSelectValue("aae008",response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.hkc301.value=response.data.hkc301;
		document.all.hkc001.value=response.data.hkc001;
		document.all.bxyxqBZ.value=response.data.bxyxqBZ;
		document.all.checktest.value="0";
	//	document.all.hkc001.value=response.data.hkc001;
	//	document.all.hkc001.value=response.data.hkc001;
	//	document.all.hkc001.value=response.data.hkc001;
		if(hkc142=='4'||hkc142=='1'||hkc142=='8'){
			if(a==document.all.aae030a.value && b==document.all.aae031a.value){
				odin.setSelectValue("jcbxbz",'0');
			}else{
				odin.setSelectValue("jcbxbz",'1');
			}
		}else{
			odin.setSelectValue("jcbxbz",'0');
		}
		changeColor();
	}else{
		var grid=Ext.getCmp("gridexp").store;
		var exp_list=new Array(response.data.expData.length);
		//alert(exp_list);
		for(var i=0;i<response.data.expData.length;i++){
			exp_list[i]=new Ext.data.Record({});
			var expcla=response.data.expData[i].expcla;;
			if(expcla=='0'||expcla=='3'){
				exp_list[i].data.check=true;
			}else if(expcla=='1'||expcla=='2' ||expcla=='3'){
				exp_list[i].data.check=false;
			}else{
				exp_list[i].data.check=true;
			}
			exp_list[i].data.aac001=response.data.expData[i].aac001;
			exp_list[i].data.aaz001=response.data.expData[i].aaz001;
	  		exp_list[i].data.aac003=response.data.expData[i].aac003;
	  		exp_list[i].data.eac001=response.data.expData[i].eac001;
	  		exp_list[i].data.aae135=response.data.expData[i].aae135;
	  		exp_list[i].data.aab004=response.data.expData[i].aab004;
	  		
	  		exp_list[i].data.aae044=response.data.expData[i].aae044
	  		var ekb065=response.data.expData[i].ekb065;
	  		exp_list[i].data.ekb065=ekb065;
	  		exp_list[i].data.aaz308=response.data.expData[i].aaz308;
	  		exp_list[i].data.aaz216=response.data.expData[i].aaz216;
	  		exp_list[i].data.aae283=response.data.expData[i].aae283;
	  		exp_list[i].data.aaz217=response.data.expData[i].aaz217;
	  		exp_list[i].data.expcla=expcla;
	  		exp_list[i].data.akc194=response.data.expData[i].akc194;
	//  		exp_list[i].data.bxyxqBZ=expcla;
	  		if(exp_list[i].data.check){
	  			expsum=accAdd(expsum,ekb065);
	  			
	  		}
		}
		grid.removeAll();
		grid.add(exp_list);
		if(a==document.all.aae030a.value && b==document.all.aae031a.value){
			var expsum1=expsum*expbxbl;
		}else{
			if(expsum>bxqx){
				var expsum1=(expsum-bxqx)*expbxbl;
			}else{
				var expsum1=0;
			}
		}
		document.all.expsum.value=expsum1.toFixed(2);
		document.all.hkc200.value=response.data.hkc200;
//		document.all.aae008.value=response.data.aae008;
		odin.setSelectValue("aae008",response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.hkc301.value=response.data.hkc301;
		document.all.hkc001.value=response.data.hkc001;
		document.all.bxyxqBZ.value=response.data.bxyxqBZ;
		document.all.checktest.value="0";
	//	document.all.hkc001.value=response.data.hkc001;
	//	document.all.hkc001.value=response.data.hkc001;
	//	document.all.hkc001.value=response.data.hkc001;
		if(hkc142=='4'||hkc142=='1'){
			if(a==document.all.aae030a.value && b==document.all.aae031a.value){
				odin.setSelectValue("jcbxbz",'0');
			}else{
				odin.setSelectValue("jcbxbz",'1');
			}
		}else{
			odin.setSelectValue("jcbxbz",'0');
		}
		changeColor();
	}
}
function takeMedExpFail(response){
	
}

function changeColor(){
	var hkc142=document.all.hkc142.value;
	if (hkc142=='4'||hkc142=='8'){
		var gridColor = odin.ext.getCmp('gridexp');
		var view  = gridColor.getView();
		for(var j=0;j<gridColor.store.getCount();j++){
			var expcla = gridColor.store.getAt(j).get('expcla');
			if(expcla=="1"){
				view.addRowClass(j,'redbackgroundcolor');
			}else if(expcla=="2"){
				view.addRowClass(j,'yellowbackgroundcolor');
			}else if(expcla=="3"){
				view.addRowClass(j,'bluebackgroundcolor');
			}else{
				view.addRowClass(j,'whitebackgroundcolor');
			}
		}
	}else if(hkc142=='8'){
		var gridColor = odin.ext.getCmp('gridexpC');
		var view  = gridColor.getView();
		for(var j=0;j<gridColor.store.getCount();j++){
			var expcla = gridColor.store.getAt(j).get('expcla');
			if(expcla=="1"){
				view.addRowClass(j,'redbackgroundcolor');
			}else if(expcla=="2"){
				view.addRowClass(j,'yellowbackgroundcolor');
			}else if(expcla=="3"){
				view.addRowClass(j,'bluebackgroundcolor');
			}else{
				view.addRowClass(j,'whitebackgroundcolor');
			}
		}
	}else if(hkc142=='5'||hkc142=='10'){
		var gridColor = odin.ext.getCmp('gridexpa');
		var view  = gridColor.getView();
		for(var j=0;j<gridColor.store.getCount();j++){
			var expcla = gridColor.store.getAt(j).get('expcla');
			if(expcla=="1"){
				view.addRowClass(j,'redbackgroundcolor');
			}else if(expcla=="2"){
				view.addRowClass(j,'yellowbackgroundcolor');
			}else if(expcla=="3"){
				view.addRowClass(j,'bluebackgroundcolor');
			}else{
				view.addRowClass(j,'whitebackgroundcolor');
			}
		}
	}else{
		
	}
}
function accAdd(arg1,arg2){ 
	var r1,r2,m; 
	try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0} 
	try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0} 
	m=Math.pow(10,Math.max(r1,r2));
	return (arg1*m+arg2*m)/m;
} 
function setDate(){
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var yyyye=date.getFullYear();
	var yyyys=date.getFullYear()-1;
	var ake010S=yyyys+"-"+mm+"-"+dd;
	var ake010E=yyyye+"-"+mm+"-"+dd;
	document.all.ake010S.value=ake010S;
	document.all.ake010E.value=ake010E;
}

function setDateC(){
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var yyyye=date.getFullYear();
	//var yyyys=date.getFullYear()-1;
	var dds = date.getDate()+1;
	dds=(dds <10?"0"+dds:dds);
	//var ake010SC=yyyys+"-"+mm+"-"+dds;
	var ake010EC=yyyye+"-"+mm+"-"+dd;
	//document.all.ake010SC.value=ake010SC;
	document.all.ake010EC.value=ake010EC;	
	
	var t1 = new Date(date.valueOf() + 1*24*60*60*1000);// 日期加上指定的天数
    var dds =  t1.getDate();
    dds=(dds <10?"0"+dds:dds);
    var mm =  t1.getMonth()+1;
    mm=(mm <10?"0"+mm:mm);  
    a= t1.getFullYear() + "-" + mm + "-" + dds;
	
	
	var b = a.substr(0,4);
	b=parseInt(b)-1;
	
	document.all.ake010SC.value =b+a.substr(4,6);
	
}
function shezhi(){
	var c = document.all.aae030a.value.toString();
	var d = document.all.aae031a.value.toString();
	var bxzq = document.all.bxzq.value.toString();
	if(bxzq=="无"){
		odin.alert("报销周期不存在!");
		return;
	}else{
		document.all.ake010S.value =c.substr(0,4)+"-"+c.substr(4,2)+"-"+c.substr(6,2);
		document.all.ake010E.value =d.substr(0,4)+"-"+d.substr(4,2)+"-"+d.substr(6,2);
	}
}

function shezhiC(){
	var c = document.all.aae030a.value.toString();
	var d = document.all.aae031a.value.toString();
	var bxzqC = document.all.bxzqC.value.toString();
	if(bxzqC=="无"){
		odin.alert("报销周期不存在!");
		return;
	}else{
		document.all.ake010SC.value =c.substr(0,4)+"-"+c.substr(4,2)+"-"+c.substr(6,2);
		document.all.ake010EC.value =d.substr(0,4)+"-"+d.substr(4,2)+"-"+d.substr(6,2);
	}
}

function doAke010(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010S.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doAke010C(obj){
	doTimeC(obj);
	if(obj.value==""){
		return false;
	}
	
	var a = obj.value;
	
	a = a.replace('-', '/');//js不认2000-1-31,只认2000/1/31
           
    var t1 = new Date(new Date(a).valueOf() + 1*24*60*60*1000);// 日期加上指定的天数
    var dds =  t1.getDate();
    dds=(dds <10?"0"+dds:dds);
    var mm =  t1.getMonth()+1;
    mm=(mm <10?"0"+mm:mm);  
    a= t1.getFullYear() + "-" + mm + "-" + dds;
	
	
	var b = a.substr(0,4);
	b=parseInt(b)-1;
	
	document.all.ake010SC.value =b+a.substr(4,6);
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}


function doTabC(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function doTime(obj){
	var ake010S=document.all.ake010S.value.replace(/-/g,"");
	var ake010E=document.all.ake010E.value.replace(/-/g,"");
	var aae030a=document.all.aae030a.value.replace(/-/g,"");
	var aae031a=document.all.aae031a.value.replace(/-/g,"");
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
	var starttime = document.all.aae030a.value.toString();
	var endtime = document.all.aae031a.value.toString();
	var bxzq = document.all.bxzq.value.toString();
	if(thisTime<aae031a&&bxzq!="无"){
//		if(ake010S==aae030 && ake010E==aae031){
//			
//		}else{
			alert("新查询的开始时间要大于有效期的结束时间");
			document.all.ake010S.value = starttime.substr(0,4)+"-"+starttime.substr(4,2)+"-"+starttime.substr(6,2);
			document.all.ake010E.value = endtime.substr(0,4)+"-"+endtime.substr(4,2)+"-"+endtime.substr(6,2);
//		}
	}	
	document.all.checktest.value = "0";
}

function doTimeC(obj){
	var ake010SC=document.all.ake010SC.value.replace(/-/g,"");
	var ake010EC=document.all.ake010EC.value.replace(/-/g,"");
	var aae030a=document.all.aae030a.value.replace(/-/g,"");
	var aae031a=document.all.aae031a.value.replace(/-/g,"");
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
	var starttime = document.all.aae030a.value.toString();
	var endtime = document.all.aae031a.value.toString();
	var bxzq = document.all.bxzq.value.toString();
	//if(thisTime<aae031a&&bxzq!="无"){
//		if(ake010S==aae030 && ake010E==aae031){
//			
//		}else{
			//alert("新查询的开始时间要大于有效期的结束时间");
			//document.all.ake010S.value = starttime.substr(0,4)+"-"+starttime.substr(4,2)+"-"+starttime.substr(6,2);
			//document.all.ake010E.value = endtime.substr(0,4)+"-"+endtime.substr(4,2)+"-"+endtime.substr(6,2);
//		}
	//}	
	document.all.checktest.value = "0";
}

function doTimeA(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAke010A(obj){
	doTimeA(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010S.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}
function doTabA(obj){
	if(window.event.keyCode == "0x09"){
		doTimeA(obj);
	}
}

function changeJcbxbz(){
	jcbxbz=document.all.jcbxbz.value;
//	alert(jcbxbz);
	if (jcbxbz=="0"){
		document.all.cmflag.value=0;
	}else{
		document.all.cmflag.value=1;
	}
//	alert(document.all.cmflag.value);
	changeDisplay();
}

function changeJcbxbzC(){
	jcbxbzC=document.all.jcbxbzC.value;
//	alert(jcbxbz);
	if (jcbxbzC=="0"){
		document.all.cmflag.value=0;
	}else{
		document.all.cmflag.value=1;
	}
//	alert(document.all.cmflag.value);
	changeDisplay();
}
function tjbxje(){
	var expsum=0;
	var hkc142=document.all.hkc142.value;
	var data=Ext.getCmp('gridexpa').store.data;
	for(var i=0;i<data.length;i++){
		if(data.itemAt(i).get('check')==true){
			var bxbl=data.itemAt(i).get('bxbl');
			if(hkc142=='4'||hkc142=='8'){
				var jcbxbz=document.all.jcbxbz.value;
				if(jcbxbz==1){
					expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
				}else if(jcbxbz==0){
					expsum=accAdd(expsum,(data.itemAt(i).get('ekb065'))*expbxbl);
				}
			}else if(hkc142=='5'||hkc142=='10'){
				if(bxbl){
					expsum=accAdd(expsum,data.itemAt(i).get('ekb065')*bxbl);
				}
			}else{
				expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
			}
		}
	}
	if(hkc142=='4'|hkc142=='8'){
			if(jcbxbz==1){
				if(expsum>bxqx){
					expsum=(expsum-bxqx)*expbxbl;
				}else{
					expsum = '0.0';
				}
			}
		}
	document.all.expsuma.value=expsum.toFixed(2);
}
function doAdd(){
	nAac001 = document.all.aac001.value;
	nAac003 = document.all.aac003.value;
	nEac001 = document.all.eac001.value;
	nAae135 = document.all.aae135.value;
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var mydate=date.getFullYear()+"-"+(mm)+"-"+dd;	
	odin.addGridRowData('gridexpb',{check:nCheck,aac001:''+nAac001,aaz001:'',
		aac003:''+nAac003,eac001:''+nEac001,aae135:''+nAae135,aab004:'',aae044:'',ekb065:'',bxbl:'',aaz308:'',
		aaz216:'',aae283:'',aaz217:'',expcla:'0',akc194:mydate});
		canSave = true;
	
}
function doDel(){
		if(selectedRow == null){
			alert("请先选择要删除的行！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("gridexpb").store;
		var listData=new Array();
		
		deleteData[cNum] = benefitListStore.getAt(selectedRow).data; 
		cNum++;
	
		var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
	  		if(i != selectedRow){
	  			listData[j]=new Ext.data.Record({});
		  		listData[j].data.check=benefitListStore.data.itemAt(i).get('check');
	  			listData[j].data.aac001=benefitListStore.data.itemAt(i).get('aac001');
	  			listData[j].data.aaz001=benefitListStore.data.itemAt(i).get('aaz001');
	  			listData[j].data.aac003=benefitListStore.data.itemAt(i).get('aac003');
	  			listData[j].data.eac001=benefitListStore.data.itemAt(i).get('eac001');
	  			listData[j].data.aae135=benefitListStore.data.itemAt(i).get('aae135');
	  			listData[j].data.aab004=benefitListStore.data.itemAt(i).get('aab004');
	  			listData[j].data.aae044=benefitListStore.data.itemAt(i).get('aae044');
	  			listData[j].data.ekb065=benefitListStore.data.itemAt(i).get('ekb065');
	  			listData[j].data.bxbl=benefitListStore.data.itemAt(i).get('bxbl');
	  			listData[j].data.aaz308=benefitListStore.data.itemAt(i).get('aaz308');
	  			listData[j].data.aaz216=benefitListStore.data.itemAt(i).get('aaz216');
	  			listData[j].data.aae283=benefitListStore.data.itemAt(i).get('aae283');
	  			listData[j].data.aaz217=benefitListStore.data.itemAt(i).get('aaz217');
	  			listData[j].data.expcla=benefitListStore.data.itemAt(i).get('expcla');
	  			listData[j].data.akc194=benefitListStore.data.itemAt(i).get('akc194');
		  		j++;		
		  	}	
		}
		
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 		
		
		canSave = true;
		selectedRow = null;
	}
	
function doReady(e){
		var row = e.row;
		var column = e.column;
		if(column == 1){
			e.cancel = true; 
	}else{
			if(selectedRow != row){
				selectedRow = row;
			}
		} 
    }
function sum(){
	var expsum=0;
	var data=Ext.getCmp('gridexpb').store.data;
	for(var i=0;i<data.length;i++){
		if(data.itemAt(i).get('check')==true){
			var bxbl=data.itemAt(i).get('bxbl');
			if(bxbl){
				expsum=accAdd(expsum,data.itemAt(i).get('ekb065')*bxbl);
			}
		}
	}
	document.all.expsumb.value=expsum.toFixed(2);
}  
function changedocumpute(){
	documpute =true;
}  

function changeDisplay(){
	var hkc142=document.all.hkc142.value;
	var jcbxbz=document.all.jcbxbz.value;
	var jcbxbzC=document.all.jcbxbzC.value;
	if(hkc142=='4'){
		if(jcbxbz==1){
			document.getElementById("grid_jtcy").style.display="";//家庭成员
			document.getElementById("grid_fccl").style.display="";//房产车辆
			document.getElementById("grid_jrxx").style.display="";//金融信息
			document.getElementById("grid_jtsr01").style.display="";//家庭收入01
			document.getElementById("grid_jtsr02").style.display="";//家庭收入02
			document.getElementById("grid_jtsr03").style.display="";//家庭收入03
		}else if(jcbxbz==0){
			document.getElementById("grid_jtcy").style.display="none";//家庭成员
			document.getElementById("grid_fccl").style.display="none";//房产车辆
			document.getElementById("grid_jrxx").style.display="none";//金融信息
			document.getElementById("grid_jtsr01").style.display="none";//家庭收入01
			document.getElementById("grid_jtsr02").style.display="none";//家庭收入02
			document.getElementById("grid_jtsr03").style.display="none";//家庭收入03
		}
	}else if(hkc142=='8'){
		if(jcbxbzC==1){
			document.getElementById("grid_jtcy").style.display="";//家庭成员
			document.getElementById("grid_fccl").style.display="";//房产车辆
			document.getElementById("grid_jrxx").style.display="";//金融信息
			document.getElementById("grid_jtsr01").style.display="";//家庭收入01
			document.getElementById("grid_jtsr02").style.display="";//家庭收入02
			document.getElementById("grid_jtsr03").style.display="";//家庭收入03
		}else if(jcbxbzC==0){
			document.getElementById("grid_jtcy").style.display="none";//家庭成员
			document.getElementById("grid_fccl").style.display="none";//房产车辆
			document.getElementById("grid_jrxx").style.display="none";//金融信息
			document.getElementById("grid_jtsr01").style.display="none";//家庭收入01
			document.getElementById("grid_jtsr02").style.display="none";//家庭收入02
			document.getElementById("grid_jtsr03").style.display="none";//家庭收入03
		}
	}else if(hkc142=='5'||hkc142=='10'){
		document.getElementById("grid_jtcy").style.display="none";//家庭成员
		document.getElementById("grid_fccl").style.display="none";//房产车辆
		document.getElementById("grid_jrxx").style.display="none";//金融信息
		document.getElementById("grid_jtsr01").style.display="none";//家庭收入01
		document.getElementById("grid_jtsr02").style.display="none";//家庭收入02
		document.getElementById("grid_jtsr03").style.display="none";//家庭收入03
	}else{
		document.getElementById("grid_jtcy").style.display="";//家庭成员
		document.getElementById("grid_fccl").style.display="";//房产车辆
		document.getElementById("grid_jrxx").style.display="";//金融信息
		document.getElementById("grid_jtsr01").style.display="";//家庭收入01
		document.getElementById("grid_jtsr02").style.display="";//家庭收入02
		document.getElementById("grid_jtsr03").style.display="";//家庭收入03
	}
}
function jxchange(){
	var jxxf = document.all.jxxf.value;
	if(jxxf==null||jxxf==' '){
		alert("请输入就学学费");
	}
	
	var gxzc = document.all.gxzc.value;
	var jxxf1=parseFloat(jxxf)+parseFloat(gxzc);
	document.all.gxzc.value=jxxf1.toFixed(2);
}

function tschange(){
	var tsyyfy = document.all.tsyyfy.value;
	var gxzc = document.all.gxzc.value;
	var tsyyfy1=parseFloat(tsyyfy)+parseFloat(gxzc);
	document.all.gxzc.value=tsyyfy1.toFixed(2);
}

function qtchange(){
	var qtylje = document.all.qtylje.value;
	var gxzc = document.all.gxzc.value;
	var qtylje1=parseFloat(gxzc)-parseFloat(qtylje);
	document.all.gxzc.value=qtylje1.toFixed(2);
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
	   var businessType = "H10001";
	   var hkc142 = document.all.hkc142.value;
	   var acceptno = document.all.acceptno.value;
	   if(hkc142 == '1'||hkc142 == '2'||hkc142 == '8'){      //如果没有调用业务映像系统则为正常流程（后期控制低保等必须调用系统）
	       if(acceptno == '1'){
			   getImanAcceptNo(businessType,getImanNoSuccess1,null);
	       }else{
	           save();
	       }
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
	if(MDParam.param2!='H10001'){
		fla = ""
	}
	return "<a href='javascript:showimanDetail("+opseno+")'>"+fla+"</a>";
}    
function showimanDetail(opseno){
	var rs = window.showModalDialog(contextPath+"/pages/imagelist/ImageList.jsp?opseno="+opseno+"&aaa121='"+MDParam.param2+
			"'&flag=0&acceptno=0",null,"help:no;status:no;dialogWidth:37;dialogHeight:26");
}



