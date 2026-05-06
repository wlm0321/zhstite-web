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

function doSelect(record){
	document.all.aac001.value=record.aac001;
	openApplyInfoList();
//	takeHkc001(record.aac001,takeHkc001Succ,takeHkc001Fail);
	
}

function takeHkc001Succ(response){
	document.all.hkc001.value=response.data;
	var aac001=document.all.aac001.value;
	var dto={};
    	dto.hkc001=document.all.hkc001.value;
    	dto.aac001=aac001;
    	dto.hkc142=document.all.hkc142.value;
    	dto.flag=null;
	queryInfo(dto,querySucc,queryFail);
}
function takeHkc001Fail(response){
	
}

function openApplyInfoList(){
	var aac001=document.all.aac001.value;
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/queryresults/ApplyInfoList.jsp?aac001="+aac001,window,"status:no;scroll:yes;dialogWidth:480px;dialogHeight:330px");
	
	if(rs!=null){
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
		queryInfo(dto,querySucc,queryFail);
	}else{
		alert("没有选择要查询的核对类型信息!")
		odin.reset();
	}
}

function querySucc(response){
	var aac001 = document.all.aac001.value;
	var hkc001 = document.all.hkc001.value;
	checkPersonHD(aac001,hkc001,checkPersonSucc,checkPersonFail);
	
//	alert("查询成功！");
	var data=response.data[0].interfaceList;;
	var sb_num=0;//社保数据1
	var cg_num=0;//车管所2
	var fg_num=0;//房管局3
	var gj_num=0;//公积金4
	var gs_num=0;//工商局5
	var yh_num=0;//银行6
	
//	var grid1=Ext.getCmp("gridItem1").store;
//	var grid2=Ext.getCmp("gridItem2").store;
//	var grid3=Ext.getCmp("gridItem3").store;
//	var grid4=Ext.getCmp("gridItem4").store;
//	var grid5=Ext.getCmp("gridItem5").store;
//	var grid6=Ext.getCmp("gridItem6").store;
//	var hk30_sb=new Array(response.data.length);
	for(var i=0;i<data.length;i++){
//		if(i==0){
//			document.all.aac003.value=response.data[i].aac003;
//			document.all.aae135.value=response.data[i].aae135;
//		}
		if(data[i].hkc199=="1"){//存在社保数据
//			if(data[i].hkc201!=null&&data[i].hkc201!=""&&data[i].hkc201!=0){//存在养老金
//				odin.setSelectValue("hkc002","1");
//			}else{
//				odin.setSelectValue("hkc002","0");
//			}
//			if(data[i].hkc202!=null&&data[i].hkc202!=""&&data[i].hkc202!=0){//存在在发失业金额
//				odin.setSelectValue("hkc003","1");
//			}else{
//				odin.setSelectValue("hkc003","0");
//			}
			
//			hk30_sb[i]=new Ext.data.Record({});
//			alert(odin.encode(data[i].aae217));
//			hk30_sb[i].data.aae100=data[i].aae100;
//			hk30_sb[i].data.aae217=data[i].aae217;
//			hk30_sb[i].data.hkc198=data[i].hkc198;
//			hk30_sb[i].data.hkc199=data[i].hkc199;
//			hk30_sb[i].data.aac003=data[i].aac003;
//			hk30_sb[i].data.aae135=data[i].aae135;
//			hk30_sb[i].data.hkc330=data[i].hkc330;
//			hk30_sb[i].data.aac001=data[i].aac001;
//			hk30_sb[i].data.hkc201=data[i].hkc201;
//			hk30_sb[i].data.hkc202=data[i].hkc202;
//			hk30_sb[i].data.hkc203=data[i].hkc203;
//			hk30_sb[i].data.hkc204=data[i].hkc204;
//			hk30_sb[i].data.hkc205=data[i].hkc205;
//			hk30_sb[i].data.hkc206=data[i].hkc206;
//			hk30_sb[i].data.hkc207=data[i].hkc207;
//			hk30_sb[i].data.hkc208=data[i].hkc208;
//			hk30_sb[i].data.hkc209=data[i].hkc209;
//			hk30_sb[i].data.hkc210=data[i].hkc210;
//			hk30_sb[i].data.hkc211=data[i].hkc211;
//			hk30_sb[i].data.hkc212=data[i].hkc212;
//			hk30_sb[i].data.hkc213=data[i].hkc213;
//			hk30_sb[i].data.hkc214=data[i].hkc214;
//			hk30_sb[i].data.hkc215=data[i].hkc215;
//			hk30_sb[i].data.hkc216=data[i].hkc216;
//			hk30_sb[i].data.hkc217=data[i].hkc217;
//			hk30_sb[i].data.hkc218=data[i].hkc218;
//			hk30_sb[i].data.hkc219=data[i].hkc219;
//			hk30_sb[i].data.hkc220=data[i].hkc220;
//			hk30_sb[i].data.hkc221=data[i].hkc221;
//			hk30_sb[i].data.hkc222=data[i].hkc222;
//			hk30_sb[i].data.hkc223=data[i].hkc223;
//			hk30_sb[i].data.hkc224=data[i].hkc224;
//			hk30_sb[i].data.hkc225=data[i].hkc225;
//			hk30_sb[i].data.hkc226=data[i].hkc226;
//			hk30_sb[i].data.hkc227=data[i].hkc227;
//			hk30_sb[i].data.hkc228=data[i].hkc228;
//			hk30_sb[i].data.hkc229=data[i].hkc229;
//			hk30_sb[i].data.hkc230=data[i].hkc230;
//			hk30_sb[i].data.hkc231=data[i].hkc231;
//			hk30_sb[i].data.hkc232=data[i].hkc232;
//			hk30_sb[i].data.hkc233=data[i].hkc233;
//			hk30_sb[i].data.hkc234=data[i].hkc234;
//			hk30_sb[i].data.hkc235=data[i].hkc235;
//			hk30_sb[i].data.hkc236=data[i].hkc236;
//			hk30_sb[i].data.hkc237=data[i].hkc237;
//			hk30_sb[i].data.hkc238=data[i].hkc238;
//			hk30_sb[i].data.hkc239=data[i].hkc239;
//			hk30_sb[i].data.hkc240=data[i].hkc240;
//			hk30_sb[i].data.hkc241=data[i].hkc241;
//			hk30_sb[i].data.hkc242=data[i].hkc242;
//			hk30_sb[i].data.hkc243=data[i].hkc243;
//			hk30_sb[i].data.hkc244=data[i].hkc244;
//			hk30_sb[i].data.hkc245=data[i].hkc245;
//			hk30_sb[i].data.hkc246=data[i].hkc246;
//			hk30_sb[i].data.hkc247=data[i].hkc247;
//			hk30_sb[i].data.hkc248=data[i].hkc248;
//			hk30_sb[i].data.hkc249=data[i].hkc249;
//			hk30_sb[i].data.hkc250=data[i].hkc250;
//			hk30_sb[i].data.prseno=data[i].prseno;
			sb_num=sb_num+1;
		}
		if(data[i].hkc199=="2"){//存在车管所2
			cg_num=cg_num+1;
		}
		if(data[i].hkc199=="3"){//存在房管局3
			fg_num=fg_num+1;
		}
		if(data[i].hkc199=="4"){//存在公积金4
			gj_num=gj_num+1;
		}
		if(data[i].hkc199=="5"){//存在工商局5
			gs_num=gs_num+1;
		}
		if(data[i].hkc199=="6"){//存在银行6
			yh_num=yh_num+1;
		}
	}
	if(sb_num==0){//不存在养老数据
		odin.setSelectValue("hkc002","2");
		odin.setSelectValue("hkc003","2");
	}
	if(cg_num==0){//不存在车管所2数据
		odin.setSelectValue("hkc004","2");
	}
	if(fg_num==0){//不存在房管局数据
		odin.setSelectValue("hkc005","2");
	}
	if(gj_num==0){//不存在公积金数据
		odin.setSelectValue("hkc006","2");
	}
	if(gs_num==0){//不存在工商局数据
		odin.setSelectValue("hkc007","2");
	}
	if(yh_num==0){//不存在银行数据
		odin.setSelectValue("hkc008","2")
	}
	
	
	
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
}

function queryFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

//校验人员信息
function checkPersonSucc(response){
	if(response.data==null){
		odin.alert("没查询到人员基本信息！");
//		odin.reset();
		return;
	}
	
	//判断是否具有校验不通过的信息
	if(response.data.message!=null&&response.data.message!=""){
		odin.alert(response.data.message);
//		odin.reset();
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
	odin.setSelectValue("hkc013",response.data.hkc013);
	document.all.hkc014.value=response.data.hkc014;	   		
	odin.setSelectValue("hkc015",response.data.hkc015);
	odin.setSelectValue("hkc016",response.data.hkc016);
	odin.setSelectValue("hkc017",response.data.hkc017);
	document.all.hkc018.value=response.data.hkc018;
	document.all.hkc019.value=response.data.hkc019;
	document.all.hkc070.value=response.data.hkc070;
	document.all.hkc071.value=response.data.hkc071;
	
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
	
	queryInterface();
}

function checkPersonFail(response){
	odin.showErrorMessage(response);
//	odin.reset();
	return;
}

function queryInterface(){
	var aac001=document.all.aac001.value;
	var hkc001=document.all.hkc001.value;
	
	var sql_sb="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='1') and hkc199='1' and aae100='1'";
	var sql_cg="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='2') and hkc199='2' and aae100='1'";
	var sql_fg="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='3') and hkc199='3' and aae100='1'";
	var sql_gj="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='4') and hkc199='4' and aae100='1'";
	var sql_gs="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='5') and hkc199='5' and aae100='1'";
	var sql_yh="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='6') and hkc199='6' and aae100='1'";
	odin.loadPageGridWithQueryParams("gridItem1",{querySQL:sql_sb,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("gridItem2",{querySQL:sql_cg,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("gridItem3",{querySQL:sql_fg,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("gridItem4",{querySQL:sql_gj,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("gridItem5",{querySQL:sql_gs,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("gridItem6",{querySQL:sql_yh,sqlType:"SQL"});
}

