
function loadme(){
//	document.getElementById('div_old').style.display = "none"; 
//	Ext.getCmp('panel0').collapse(true);
}

//获取已经存在的接口数据
function doSelect(record){
	document.all.aac001.value=record.aac001;
	document.all.aac003.value=record.aac003;
    document.all.aae135.value=record.aae135;
	//queryInfo(record.aac001,'0','',querySucc,queryFail);
	openApplyInfoList();
	
}

function openApplyInfoList(){
	var aac001=document.all.aac001.value;
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/infoquery/ApplyInfoList.jsp?aac001="+aac001,window,"status:no;scroll:yes;dialogWidth:480px;dialogHeight:330px");
		//alert(rs);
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
		queryInfo(dto,querySucc,queryFail);
//		queryList(filter);
//		arrayStore = rs.listData;
		
//		var oweStore=Ext.getCmp("list1").store;
//  		var listData=new Array(arrayStore.length);	
//  		for(i=0;i<arrayStore.length;i++){
//            listData[i] = new Ext.data.Record({});
//            listData[i].data.lbrackrt=arrayStore[i].data.lbrackrt;
//	  		listData[i].data.field=arrayStore[i].data.field;
//	  		listData[i].data.operator=arrayStore[i].data.operator;
//	  		listData[i].data.value=arrayStore[i].data.value;
//	  		listData[i].data.values=arrayStore[i].data.values;
//	  		listData[i].data.rbracket=arrayStore[i].data.rbracket;
//	  		listData[i].data.logic=arrayStore[i].data.logic;	
//	  		listData[i].data.aaa100=arrayStore[i].data.aaa100;	
//        }
//      
//		oweStore.removeAll();
//  		oweStore.add(listData);
	}else{
		alert("没有选择要查询的核对类型信息!")
		odin.reset();
	}
}

//重新生成接口数据
function query(){
	var aac001=document.all.aac001.value;
	var hkc001=document.all.hkc001.value;
	if(aac001==null||aac001==""||aac001==0){
		alert("请先选择人员！");
		return;
	}
	var userlog=odin.doOpLog('');//获取需要保存的操作日志代码
	var dto={};
    	dto.hkc001=hkc001;
    	dto.aac001=aac001;
    	dto.hkc142=document.all.hkc142.value;
    	dto.flag="1";
    	dto.userlog=userlog;
//    	alert(odin.encode(dto));
//    	return;
	queryInfo(dto,querySucc,queryFail);
}


function querySucc(response){
	var data=response.data[0].interfaceList;
	var sb_num=0;//社保数据1
	var cg_num=0;//车管所2
	var fg_num=0;//房管局3
	var gj_num=0;//公积金4
	var gs_num=0;//工商局5
	var yh_num=0;//银行6
	var info="暂无信息";
	var info_sb="社保信息";
	var info_cg="车辆信息";
	var info_fg="房产信息";
	var info_gj="公积金信息";
	var info_gs="工商信息";
	var info_yh="银行信息";
//	odin.alert(odin.encode(response.data[0].interfaceList[0].hkc201));
	
	for(var i=0;i<data.length;i++){
		if(i==0){
//			document.all.aac003.value=response.data[i].aac003;
//			document.all.aae135.value=response.data[i].aae135;
		}
		if(data[i].hkc199=="1"){//存在社保数据
//			document.all.hkc201_sb.value=data[i].hkc201;
//			document.all.hkc202_sb.value=data[i].hkc202;
//			document.all.hkc203_sb.value=data[i].hkc203;
//			document.all.hkc204_sb.value=data[i].hkc204;
//			document.all.hkc205_sb.value=data[i].hkc205;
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
		Ext.getCmp('panel1').setTitle(info_sb+" -- "+info);
		Ext.getCmp('panel1').collapse(true);
//		document.all.hkc201_sb.value=info;
//		document.all.hkc202_sb.value=info;
//		document.all.hkc203_sb.value=info;
//		document.all.hkc204_sb.value=info;
//		document.all.hkc205_sb.value=info;
	}else{
		Ext.getCmp('panel1').setTitle(info_sb);
		Ext.getCmp('panel1').collapse(false);
	}
	//Ext.getCmp("sbgroupBox").collapse();
	//Ext.getCmp("sbgroupBox").disabled=true;
	if(cg_num==0){//不存在车管所2数据
		Ext.getCmp('panel2').setTitle(info_cg+" -- "+info);
		Ext.getCmp('panel2').collapse(true);
//		odin.setSelectValue("hkc004","2");
	}else{
		Ext.getCmp('panel2').setTitle(info_cg);
		Ext.getCmp('panel2').collapse(false);
	}
	if(fg_num==0){//不存在房管局数据
		Ext.getCmp('panel3').setTitle(info_fg+" -- "+info);
		Ext.getCmp('panel3').collapse(true);
//		odin.setSelectValue("hkc005","2");
	}else{
		Ext.getCmp('panel3').setTitle(info_fg);
		Ext.getCmp('panel3').collapse(false);
	}
	if(gj_num==0){//不存在公积金数据
		Ext.getCmp('panel4').setTitle(info_gj+" -- "+info);
		Ext.getCmp('panel4').collapse(true);
//		odin.setSelectValue("hkc006","2");
	}else{
		Ext.getCmp('panel4').setTitle(info_gj);
		Ext.getCmp('panel4').collapse(false);
	}
	if(gs_num==0){//不存在工商局数据
		Ext.getCmp('panel5').setTitle(info_gs+" -- "+info);
		Ext.getCmp('panel5').collapse(true);
//		odin.setSelectValue("hkc007","2");
	}else{
		Ext.getCmp('panel5').setTitle(info_gs);
		Ext.getCmp('panel5').collapse(false);
	}
	if(yh_num==0){//不存在银行数据
		Ext.getCmp('panel6').setTitle(info_yh+" -- "+info);
		Ext.getCmp('panel6').collapse(true);
//		odin.setSelectValue("hkc008","2");
	}else{
		Ext.getCmp('panel6').setTitle(info_yh);
		Ext.getCmp('panel6').collapse(false);
	}
//	odin.setSelectValue("hkc064","2");
//	odin.setSelectValue("hkc065","2");
	
	var aac001=document.all.aac001.value;
	var hkc001=document.all.hkc001.value;
//	var hkc142=document.all.hkc142.value;
	
	var sql_jtcy="select s.aac003 aac003,s.aae135 aae135,t.hkc001,t.aac001,t.hkc023,t.hkc072,"+
	"t.hkc024,t.hkc025,t.hkc026,t.hkc027,t.hkc028,t.hkc029,t.hkc030,t.hkc031,t.aae044,t.hkc032,"+
	"t.hkc033,t.eac149,t.hkc034,t.hkc035,t.hkc036,t.hkc037,t.hkc073,t.prseno,t.hkc167,t.hkc168,"+
	"t.aac011 from hk02 t,ac01 s where t.aac001=s.aac001 and t.hkc001 in (select hkc001 from hk01 where hkc001="+hkc001+" and aae100='1')";
	odin.loadPageGridWithQueryParams("grid0",{querySQL:sql_jtcy,sqlType:"SQL"});
	
	var sql_sb="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='1') and hkc199='1' and aae100='1'";
	var sql_cg="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='2') and hkc199='2' and aae100='1'";
	var sql_fg="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='3') and hkc199='3' and aae100='1'";
	var sql_gj="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='4') and hkc199='4' and aae100='1'";
	var sql_gs="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='5') and hkc199='5' and aae100='1'";
	var sql_yh="select * from hk30 t where t.hkc198 in (select hkc198 from hk29 where hkc001="+hkc001+" and hkc199='6') and hkc199='6' and aae100='1'";
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql_sb,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("grid2",{querySQL:sql_cg,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("grid3",{querySQL:sql_fg,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("grid4",{querySQL:sql_gj,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("grid5",{querySQL:sql_gs,sqlType:"SQL"});
	odin.loadPageGridWithQueryParams("grid6",{querySQL:sql_yh,sqlType:"SQL"});
	
}

function queryFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function doReset(){
	odin.reset();
	return;
}



