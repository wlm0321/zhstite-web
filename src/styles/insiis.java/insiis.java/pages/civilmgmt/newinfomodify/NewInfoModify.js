var rowNum = null;
	
	function doClick(grid,rowIndex,e){
		rowNum = rowIndex;  
		alert(rowNum);
	}

//查询人员之后调用校验程序
function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	document.all.flag.value="";
	checkPerson(aac001,takeSucc,checkPersonFail);
}


//校验人员信息
function checkPersonSucc(response){
	if(response.data==null){
		alert("没查询到人员基本信息！");
		odin.reset();
		return;
	}
	
	document.all.aac001.value=response.data.aac001;
	document.all.aac004.value=response.data.aac004;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc078.value=response.data.hkc078;
	document.all.hkc079.value=response.data.hkc079;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	
	odin.setSelectValue("aab301",response.data.aab301);
	odin.setSelectValue("eab009",response.data.eab009);
	odin.setSelectValue("eab030",response.data.eab030);
	var message=response.data.message;
	if(message!=null&&message!=""){
		if(confirm(message)){
			takeInfo(response.data.aac001,takeSucc,takeFail);
		}
	}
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
	//alert(response.data.aac001);
	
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
	
	//赋值支付信息
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.hkc200.value=response.data.hkc200;
	document.all.hkc301.value=response.data.hkc301;
	
	//用电户号
	document.all.hkc321.value=response.data.hkc321;
	//用电户名
	document.all.hkc322.value=response.data.hkc322;
	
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
	odin.setSelectValue("hkc187",response.data.hkc187);
	
	var hkc020=response.data.hkc020;
	
	document.all.hkc188.value=response.data.hkc188;
	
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
  		hkc2_list[i].data.aaa='<a href=javascript:doDelete('+response.data.hkc2Data[i].aac001+');>删除</a>';
	}
	grid.removeAll();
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
	
	getTownPerson();
    changeHkc013();
}

/**
 * 计算孤儿和重度残疾的城镇人员
 */
function getTownPerson(){
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    var hkc097_c=0
	    var hkc179_c=0;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("hkc028")=="6"){//判断是否为重度残疾
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc097_c=hkc097_c+1;
	    		}
	    	}
	    	if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc179_c=hkc179_c+1;
	    		}
	    	}
		} 
		document.all.hkc097_c.value=hkc097_c;
		document.all.hkc179_c.value=hkc179_c;
}

function checkPersonFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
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
	calHome();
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
/**
 * 计算家庭收入合计
 */
function calHome(){
	var hkc038=document.all.hkc038.value;//粮食类
	var hkc039=document.all.hkc039.value;//蔬 菜 类
	var hkc040=document.all.hkc040.value;//林 果 类
	var hkc044=document.all.hkc044.value;//养猪、禽类
    var hkc042=document.all.hkc042.value;//水产养殖类
    var hkc046=document.all.hkc046.value;//其他养殖业
	var hkc041=document.all.hkc041.value;//其它类收入
	var hkc043=document.all.hkc043.value;//劳动力固定性收入
	var hkc045=document.all.hkc045.value;//劳动力临时收入
	var hkc047=document.all.hkc047.value;//经营性收入
	var hkc048=document.all.hkc048.value;//财产性收入
	var hkc049=document.all.hkc049.value;//转移性收入
	var hkc186=document.all.hkc186.value;//赡养、抚养、扶养收入
	var hkc093=0;
	if(hkc038!=null&&hkc038!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc038);
	}
	if(hkc039!=null&&hkc039!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc039);
	}
	if(hkc040!=null&&hkc040!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc040);
	}
	if(hkc044!=null&&hkc044!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc044);
	}
	if(hkc042!=null&&hkc042!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc042);
	}
	if(hkc046!=null&&hkc046!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc046);
	}
	if(hkc041!=null&&hkc041!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc041);
	}
	if(hkc043!=null&&hkc043!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc043);
	}
	if(hkc045!=null&&hkc045!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc045);
	}
	if(hkc047!=null&&hkc047!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc047);
	}
	if(hkc048!=null&&hkc048!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc048);
	}
	if(hkc049!=null&&hkc049!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc049);
	}
	if(hkc186!=null&&hkc186!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc186);
	}
	document.all.hkc093.value=hkc093;
	//alert(document.all.hkc176.value);
	if(document.all.hkc176.value!="0"){
		var hkc094=hkc093/parseInt(document.all.hkc176.value);
		document.all.hkc094.value=hkc094.toFixed(2);//年人均收入
		document.all.hkc095.value=(hkc094/parseInt(document.all.hkc090.value)).toFixed(2);//月人均收入
	}else{
		document.all.hkc094.value=0;//年人均收入
		document.all.hkc095.value=0;//月人均收入
	}
	
	clcHKC096();
	
}

/**
 * 计算人员低保待遇
 */
function clcHKC096(){
	var hkc009=document.all.hkc009.value;//申请类别
	var hkc013=document.all.hkc013.value;//家庭户口
	var hkc176=document.all.hkc176.value;//享受待遇人数
	var hkc179=document.all.hkc179.value;//其中孤儿数
	var hkc180=document.all.hkc180.value;//其中城镇人数
	var hkc181=document.all.hkc181.value;//其中农村人数
	var hkc097=document.all.hkc097.value;//其中重度残疾人数
	var hkc098=document.all.hkc098.value;//低保标准
	var hkc095=document.all.hkc095.value;//低保月人均收入
	var hkc182=document.all.hkc182.value;//城镇低保标准
	var hkc183=document.all.hkc183.value;//农村低保标准
	var hkc179_c=document.all.hkc179_c.value;//城镇孤儿人数
	var hkc097_c=document.all.hkc097_c.value;//城镇重度残疾人数
	var hkc009=document.all.hkc009.value;//申请类别
	var bcje=0;//补差金额
	var hkc096=0;//家庭应发金额
	
	if(hkc009==null||hkc009==""){
		document.all.hkc096.value=0;
		return;
	}
	if(hkc176==null||hkc176==""||hkc176=="0"){
		document.all.hkc096.value=0;
		return;
	}
	if(hkc095==null||hkc095==""||hkc095=="0"){
		document.all.hkc096.value=0;
		return;
	}
	
	if(hkc009==null||hkc009=="3"||hkc009=="4"){//为边缘户申请。。。没有补足到60
		/**
		 * 低保待遇算法，（低保待遇标准-月人均收入）*（待遇享受人数-孤儿数-重度残疾人数）+孤儿数*60+重度参数人数*低保待遇标准
		 * 如果家庭户口选择为 混合家庭，则其中的低保标准参考人员的户口性质获取
		 */
		 if(hkc013!=null&&hkc013=="3"){//为混合家庭
		 	if(parseInt(hkc180)>0){//表示存在城镇人员
		 		hkc096=(parseFloat(hkc182)-parseFloat(hkc095))*(parseFloat(hkc180)-parseFloat(hkc179_c)-parseFloat(hkc097_c))
		 		        +parseFloat(hkc179_c)*60
		 		        +parseFloat(hkc097_c)*parseFloat(hkc182);
		 	}
		 	if(parseInt(hkc181)>0){//表示存在农村人员
		 		hkc096=hkc096+(parseFloat(hkc183)-parseFloat(hkc095))*(parseFloat(hkc181)-parseFloat(hkc179)+parseFloat(hkc179_c)-parseFloat(hkc097)+parseFloat(hkc097_c))
		 		        +(parseFloat(hkc179)-parseFloat(hkc179_c))*60
		 		        +(parseFloat(hkc097)-parseFloat(hkc097_c))*parseFloat(hkc183);
		 	}
		 	
		 }else{
		 	hkc096=(parseFloat(hkc098)-parseFloat(hkc095))*(parseFloat(hkc176)-parseFloat(hkc179)-parseFloat(hkc097))
		 	       +parseFloat(hkc179)*60
		 	       +parseFloat(hkc097)*parseFloat(hkc098);
		 }
	}else{//为低保申请 需要有补足算法
	     if(hkc013!=null&&hkc013=="3"){//为混合家庭
	 	        if(parseInt(hkc180)>0){//表示存在城镇人员
		 		bcje=parseFloat(hkc182)-parseFloat(hkc095);//获取城镇补差金额
		 		if(bcje<60){//补差金额不到60的补足到60
		 			bcje=60;
		 		}
		 		hkc096=bcje*(parseFloat(hkc180)-parseFloat(hkc179_c)-parseFloat(hkc097_c))
		 		        +parseFloat(hkc179_c)*60
		 		        +parseFloat(hkc097_c)*parseFloat(hkc182);
	 	        }
			 	if(parseInt(hkc181)>0){//表示存在农村人员
			 		bcje=parseFloat(hkc183)-parseFloat(hkc095);//获取农村补差金额
			 		if(bcje<60){//补差金额不到60的补足到60
			 			bcje=60;
			 		}
			 		hkc096=hkc096+bcje*(parseFloat(hkc181)-parseFloat(hkc179)+parseFloat(hkc179_c)-parseFloat(hkc097)+parseFloat(hkc097_c))
			 		        +(parseFloat(hkc179)-parseFloat(hkc179_c))*60
			 		        +(parseFloat(hkc097)-parseFloat(hkc097_c))*parseFloat(hkc183);
			 	}
		 }else{//正常计算
		 	bcje=parseFloat(hkc098)-parseFloat(hkc095);//获取补差金额
	 		if(bcje<60){//补差金额不到60的补足到60
	 			bcje=60;
	 		}
		 	hkc096=bcje*(parseFloat(hkc176)-parseFloat(hkc179)-parseFloat(hkc097))
		 	       +parseFloat(hkc179)*60
		 	       +parseFloat(hkc097)*parseFloat(hkc098);
		 }
	 }
	
	
	 if(hkc096<0){
	 	hkc096=0;
	 }
	 document.all.hkc096.value=Math.ceil(hkc096.toFixed(2));
}


//点击保存调用事件
function save(){
//		var hkc166=document.all.hkc166.value.replace(/\s/img, "");
//		if(hkc166!=""&&fucCheckLength(hkc166)!=6){
//			alert("邮政编码必须为6位!");
//			return false;
//		}
		checkBankAcc();
		var hkc095=document.all.hkc095.value;
		var hkc098=document.all.hkc098.value;
		var bz=parseFloat(hkc098);
		var hkc013=document.all.hkc013.value;
		if(hkc013!=null&&hkc013!='3'){
			if(parseFloat(hkc095)>parseFloat(bz)){
				alert("该申请家庭月人均收入大于"+bz+"(低保标准)");
				return false;
			}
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
        //alert(document.all.hkc2Data.value.toString());
	 	odin.submit(NewInfoModifyForm,saveSucc,saveFail);
}

function saveSucc(response){
	var flag=document.all.flag.value;
	alert("修改成功！");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}


/**
 * 根据低保申请类型来获取低保边缘户标准
 */
function changeHkc009Value(){
	var aac001=document.all.aac001.value;
	if(aac001==""){
		alert("请先选择人员！");
		odin.setSelectValue("hkc009","");
		return;
	}
	var hkc009 = document.all.hkc009.value;
	if(hkc009!=""){
		changeHkc009(hkc009,changeSucc,changeFail);
	}
}

function changeSucc(response){
	document.all.hkc098.value=response.data.hkc098;
	document.all.hkc182.value=response.data.hkc182;
	document.all.hkc183.value=response.data.hkc183;
	calHome();
}

function changeFail(response){
	odin.showErrorMessage(response);
}

function doReset(){
	odin.reset();
	return;
}

function getEab009(){
	odin.setSelectValue("eab009",null);
	clearEab009();
	odin.setSelectValue("eab030",null);
 	clearEab030();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301," aaa102 not in(102,104,106,107,203) ",true);
   }

function getEab030(){
	odin.setSelectValue("eab030","");
	clearEab030();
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
   
    /**
    * 修改人员信息并计算其修改后可能变化的待遇
    */
   function aftereditgird(e){
   		change(e);
   		var hkc097=0;
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    var hkc179=0;
	    var hkc180=0;
	    var hkc181=0;
	    var hkc176=0;
	    var hkc097_c=0
	    var hkc179_c=0;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("hkc028")=="6"){//判断是否为重度残疾
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc097_c=hkc097_c+1;
	    		}
	    		hkc097=hkc097+1;
	    	}
	    	if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc179_c=hkc179_c+1;
	    		}
	    		hkc179=hkc179+1;
	    	}
	    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
	    		hkc176=hkc176+1;
	    		//alert(data.itemAt(i).get("hkc073"));
	    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
	    			hkc181=hkc181+1;
	    		}else{
	    			hkc180=hkc180+1;
	    		}
	    		
	    	}
	    }
	    document.all.hkc097.value=hkc097;
	    document.all.hkc179.value=hkc179;
	    document.all.hkc180.value=hkc180;
	    document.all.hkc181.value=hkc181;
	    document.all.hkc176.value=hkc176;
	    document.all.hkc097_c.value=hkc097_c;
	    document.all.hkc179_c.value=hkc179_c;
	    calHome();
   }
   
   
  function openEmpInfoCommonQuery(){
  	var aac001=document.all.aac001.value;
  	if(aac001==null||aac001==""){
  		alert("请先选择申请人！");
  		return;
  	}
  	var obj={};
  	obj.flag="modify";
  	obj.aac001=aac001;
  	
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/inforeg/FamilyMemberInfoReg.jsp",obj,"help:no;status:no;dialogWidth:50;dialogHeight:32");
	if(rs){
		var hkc097=0;
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    var hkc179=0;
	    var hkc180=0;
	    var hkc181=0;
	    var hkc176=0;
	    var hkc097_c=0
	    var hkc179_c=0;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("aac001")==rs.aac001){
	    		alert("该人员已经在存在！");
	    		return;
	    	}
	    	if(data.itemAt(i).get("hkc028")=="6"){//判断是否为重度残疾
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc097_c=hkc097_c+1;
	    		}
	    		hkc097=hkc097+1;
	    	}
	    	if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
	    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc179_c=hkc179_c+1;
	    		}
	    		hkc179=hkc179+1;
	    	}
	    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
	    		hkc176=hkc176+1;
	    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
	    			hkc181=hkc181+1;
	    		}else{
	    			hkc180=hkc180+1;
	    		}
	    		
	    	}
		}    
		var aac006_1=rs.aac006;
		odin.addGridRowData('gridItem',{aaa:'<a href=javascript:doDelete('+rs.aac001+');>删除</a>',aac001:rs.aac001,hkc023:rs.hkc023,aae144:rs.hkc072,aac003:rs.aac003,
		         aae135:rs.aae135,age:rs.age,aac006:aac006_1,aac004:rs.aac004,hkc073:rs.hkc073,hkc026:rs.hkc026,
		         hkc025:rs.hkc025,hkc027:rs.hkc027,hkc028:rs.hkc028,hkc167:rs.hkc167,hkc168:rs.hkc168,hkc029:rs.hkc029,aac011:rs.aac011,hkc030:rs.hkc030,
		         hkc031:rs.hkc031,aae044:rs.aae044,hkc032:rs.hkc032 ,hkc033:rs.hkc033,eac149:rs.eac149,hkc034:rs.hkc034});
		document.all.hkc014.value=count+1;
		if(rs.hkc028!=null&&rs.hkc028=="6"){
			if(rs.hkc073=="2"){
				document.all.hkc097_c.value=hkc097_c+1;
    		}
			document.all.hkc097.value=hkc097+1;
		}
		if(rs.hkc029=="13"){//判断是否为孤儿
    		document.all.hkc179.value=hkc179+1;
    		if(rs.hkc073=="2"){
				document.all.hkc179_c.value=hkc179_c+1;
    		}
	    }
    	if(rs.hkc023=="1"){//为家庭人员
    		document.all.hkc176.value=hkc176+1;
    		if(rs.hkc073=="1"){//为农村人员
    			document.all.hkc181.value=hkc181+1;
    		}else{
    			document.all.hkc180.value=hkc180+1;
    		}
    		
    	}
		changeHkc018();
		calHome();
	}
	
}

function doModify(){
	alert("修改");
}
	
//删除家庭成员信息
function doDelete(aac001){
	if(confirm("确定删除该人员信息！")){
		doDelete1(aac001);
	}
	return;
}

/**
 * 根据传入的人员内码删除其信息
 */
function doDelete1(aac001){
	var grid=Ext.getCmp('gridItem').store;
    var data=grid.data;
    var count = data.length;
    var hkc097=document.all.hkc097.value;
    var hkc179=document.all.hkc179.value;
    var hkc180=document.all.hkc180.value;
    var hkc181=document.all.hkc181.value;
    var hkc176=document.all.hkc176.value;
    var hkc179_c=document.all.hkc179_c.value;
    var hkc097_c=document.all.hkc097_c.value;
    for(var i=0;i<count;i++){
    	if(data.itemAt(i).get("aac001")==aac001){
    		if(data.itemAt(i).get("hkc028")=="6"){
    			//alert(hkc097);
    			if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc097_c=hkc097_c-1;
	    		}
    			hkc097=hkc097-1;
    		}
    		if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
    			if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
	    			hkc179_c=hkc179_c-1;
	    		}
	    		hkc179=hkc179-1;
	    	}
	    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
	    		hkc176=hkc176-1;
	    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
	    			hkc181=hkc181-1;
	    		}else{
	    			hkc180=hkc180-1;
	    		}
	    		
	    	}
	    	count=count-1;
    		grid.remove(data.itemAt(i));
    	}
	}
	//alert(hkc097);
	document.all.hkc014.value=count;
	document.all.hkc097.value=hkc097;  
	document.all.hkc179.value=hkc179;
	document.all.hkc180.value=hkc180;
	document.all.hkc181.value=hkc181;
	document.all.hkc176.value=hkc176;
	document.all.hkc179_c.value=hkc179_c;
	document.all.hkc097_c.value=hkc097_c;
	changeHkc018();
	calHome();  
	//alert("删除");
	
}


function changeHkc018(){
	var hkc018=document.all.hkc018.value;
	if(hkc018=="" || hkc018==0){
		
	}else{
		var hkc014=document.all.hkc014.value;
		if(hkc014==""||hkc014==0){
			
		}else{
			document.all.hkc019.value=(hkc018/hkc014).toFixed(2);;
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

function change(e){
    var grid = e.grid;
    //var record = e.record;
    var field = e.field;
    //var originalValue = e.originalValue;
    var value = e.value;
    var row = e.row;
   	// var column = e.column;
    //var cancel = e.cancel;
  	var sel_data;
	if (odin.cueSelectArrayData.length > 0) {
		eval("window." + field + "_select = odin.cueSelectArrayData; ");
	}
    if(eval("window."+field+"_select")){
        sel_data  = eval(field+"_select");
        for(i=0;i<sel_data.length;i++){
            if(sel_data[i][1] == value){
                grid.store.getAt(row).set(field,sel_data[i][0]);
            }
        }
    }
    var rowData = grid.store.getAt(row);
}

function fucCheckLength(strTemp)   {   
	var i,sum;   
	sum=0;   
	for(i=0;i<strTemp.length;i++)   
	{   
	  if ((strTemp.charCodeAt(i)>=0) && (strTemp.charCodeAt(i)<=255))   
	    sum=sum+1;   
	  else  
	    sum=sum+2;   
	}   
	return sum;   
}
function checkBankAcc(){
	var hkc010=document.all.hkc010.value;
	var aae010=document.all.aae010.value;
	if(hkc010!="2"){
		var sql="select * from hk50_bank where paybankacc="+aae010+" and bankflag='1'";
		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
		odin.commonQuery(params,chkBankAccSucc,chkBankAccFail,null);
	}
}
function chkBankAccSucc(rs){
	if(rs.data.totalCount=="1"){
		alert("不是五保对象,银行帐号不能为核算中心帐号！");
 		return false;
	}
}
function chkBankAccFail(rs){
	odin.showErrorMessage(rs.mainMessage);
}

