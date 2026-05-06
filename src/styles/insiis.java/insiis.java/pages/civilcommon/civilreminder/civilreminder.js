  
var bsCount1="";
var bsCount2="";
var bsCount3="";
var bsCount4="";
var bsCount7="";
//var newStr6="select '查看:loginfo6' aaa, a.hkc001,a.aac001,d.aac003,d.aae135,f.hkc142,f.aab301,f.eab009,f.eab030 from hk20 a,hkc4 b, hk20 c, ac01 d, " +
//		"(select * from hk07 where aae100 = '1') e, hk01 f,  hk25 g where a.hkc001 = b.hkc001 and " +
//		"a.hkc001 = c.hkc001(+) and a.hkc001 = e.hkc001(+) and a.hkc001 = f.hkc001(+) and a.hkc001 = " +
//		"g.hkc001(+) and a.hkc053 = '1' and a.aac001 = d.aac001 and ((b.hkc051 = 'H10001' and b.hkc184 " +
//		"= '1' and g.functionid = '6d08b47e354ade2512c25bd46888017c' and g.hkc312 = '1' and g.hkc313 = '0' " +
//		"and g.hkc314 = '1') or(b.hkc051 = 'H10004' and b.hkc184 = '2' and g.hkc312 = '1' and g.hkc313 = '0'" +
//		" and g.hkc314 = '1')) and a.aae011 in(select username from sysuser where userid in ((Select distinct " +
//		"a.userid From Sysuserarearef a, (select t.aaa100, t.aaa102  from (select * from aa10 where aaa100 In " +
//		"('AAB301', 'EAB009', 'EAB030') and aae100 = '1') t start with t.aaa102 In (Select areaid  From " +
//		"Sysuserarearef Where userid = '"+userid+"') connect by prior t.aaa102 = t.aaa105) b  where a.aaa100 = b.aaa100 " +
//		"and a.areaid = b.aaa102)))";
var warnMsg0="";
function query(){
	odin.loadPageGridWithQueryParams("grid",{});//odin.loadPageGridWithQueryParams("grid",{aaz001:aaz001});
}


function LoadMe(){
	bsCount1="";
	bsCount2="";
	bsCount3="";
	bsCount4="";
	warnMsg0="";
	var sql="select * from aa99 where bstype='CIVILBS' and mgtype='WARN'";
	var params = {};
	params.querySQL = sql;
	params.sqlType = "SQL";
	//alert(params);
	odin.commonQuery(params,warnSucc,warnFail,null);
}
function warnSucc(rs){
	if(rs.data.totalCount=="1"){
		if(rs.data.data[0].flag=="0"){
			window.opener=null;
			window.open('','_self');
			window.close();
		}else if(rs.data.data[0].flag=="1"){
			var reg=new RegExp(":userid","g"); //创建正则RegExp对象   
			var sqlStr=rs.data.data[0].sql.replace(reg,"'"+userid+"'");  
			
			var params = {};
			params.querySQL = sqlStr;
			params.sqlType = "SQL";
			odin.commonQuery(params,showSucc,showFail,null);
		}
	}
}
function showSucc(rs){
//	odin.alert(odin.encode(rs));
	for(var i=0;i<rs.data.data.length;i++){
		warnMsg0=warnMsg0+rs.data.data[i].msg;
	}
	window.parent.document.getElementById("warn").innerText=warnMsg0;
	//显示待办业务列表
	var sql="select * from aa99 where bstype='CIVILBS' and mgtype like '%CIVIL%' order by mgtype";
	var params = {};
	params.querySQL = sql;
	params.sqlType = "SQL";
	odin.commonQuery(params,civilSucc,civilFail,null);
}
function showFail(rs){
	odin.showErrorMessage(rs.mainMessage);
}
function civilSucc(rs){
	for(var i=0;i<rs.data.data.length;i++){
		var reg=new RegExp(":userid","g"); //创建正则RegExp对象   
		var newStr=rs.data.data[i].sql.replace(reg,"'"+userid+"'");  
		if(rs.data.data[i].mgtype=="CIVIL0001"){
			if(rs.data.data[i].flag=="1"){
				queryBS1(newStr);
			}else{
				document.getElementById('div_c1').style.display = "none"; 
			}
		}else if(rs.data.data[i].mgtype=="CIVIL0002"){
			if(rs.data.data[i].flag=="1"){
				queryBS2(newStr);
			}else{
				document.getElementById('div_c2').style.display = "none"; 
			}
		}else if(rs.data.data[i].mgtype=="CIVIL0003"){
			if(rs.data.data[i].flag=="1"){
				queryBS3(newStr);
			}else{
				document.getElementById('div_c3').style.display = "none";
			}
		}else if(rs.data.data[i].mgtype=="CIVIL0004"){
			if(rs.data.data[i].flag=="1"){
				queryBS4(newStr);
			}else{
				document.getElementById('div_c4').style.display = "none";
			}
		}else if(rs.data.data[i].mgtype=="CIVIL0005"){
			if(rs.data.data[i].flag=="1"){
				queryBS5(newStr);
			}else{
				document.getElementById('div_c5').style.display = "none";
			}
		}else if(rs.data.data[i].mgtype=="CIVIL0006"){
			if(rs.data.data[i].flag=="1"){
				queryBS6(newStr);
			}else{
				document.getElementById('div_c6').style.display = "none";
			}
		}else if(rs.data.data[i].mgtype=="CIVIL0007"){
			if(rs.data.data[i].flag=="1"){
				queryBS7(newStr);
			}else{
				document.getElementById('div_c7').style.display = "none";
			}
		}else{
			null;
		}
	}
}
function civilFail(rs){
	odin.showErrorMessage(rs.mainMessage);
}
function warnFail(rs){
	odin.showErrorMessage(rs.mainMessage);
}
//业务001 低保业务==============================================================
function queryBS1(strSql){
	odin.loadPageGridWithQueryParams("grid1",{querySQL:strSql,sqlType:"SQL"});
	
	var params = {};
	params.querySQL = strSql;
	params.sqlType = "SQL";
	odin.commonQuery(params,countSucc1,countFail1,null);
}
function countSucc1(rs){
	
	var aCount="0"; 
	if(rs.data.totalCount!=""){
		aCount=rs.data.totalCount;
	}else{
		aCount="0";
	}
	Ext.getCmp('panel1').setTitle('低保业务 -- 有<'+aCount+">笔待办业务");
	bsCount1=aCount;
}
function countFail1(rs){
	odin.showErrorMessage(rs.mainMessage);
}

//业务002 低收入业务==============================================================
function queryBS2(strSql){
	odin.loadPageGridWithQueryParams("grid2",{querySQL:strSql,sqlType:"SQL"});
	
	var params = {};
	params.querySQL = strSql;
	params.sqlType = "SQL";
	odin.commonQuery(params,countSucc2,countFail2,null);
}
function countSucc2(rs){
	var aCount="0"; 
	if(rs.data.totalCount!=""){
		aCount=rs.data.totalCount;
	}else{
		aCount="0";
	}
	Ext.getCmp('panel2').setTitle('低收入业务 -- 有<'+aCount+">笔待办业务");
	bsCount2=aCount;
}
function countFail2(rs){
	odin.showErrorMessage(rs.mainMessage);
}

//业务003 死亡人员==============================================================
function queryBS3(strSql){
	odin.loadPageGridWithQueryParams("grid3",{querySQL:strSql,sqlType:"SQL"});
	
	var params = {};
	params.querySQL = strSql;
	params.sqlType = "SQL";
	odin.commonQuery(params,countSucc3,countFail3,null);
}
function countSucc3(rs){
	var aCount="0"; 
	if(rs.data.totalCount!=""){
		aCount=rs.data.totalCount;
	}else{
		aCount="0";
	}
	Ext.getCmp('panel3').setTitle('死亡人员 -- 有<'+aCount+">个死亡人员需处理");
	bsCount3=aCount;
}
function countFail3(rs){
	odin.showErrorMessage(rs.mainMessage);
}

//业务004 新增参保人员==============================================================
function queryBS4(strSql){
	odin.loadPageGridWithQueryParams("grid4",{querySQL:strSql,sqlType:"SQL"});
	
	var params = {};
	params.querySQL = strSql;
	params.sqlType = "SQL";
	odin.commonQuery(params,countSucc4,countFail4,null);
}
function countSucc4(rs){
	var aCount="0"; 
	if(rs.data.totalCount!=""){
		aCount=rs.data.totalCount;
	}else{
		aCount="0";
	}
	Ext.getCmp('panel4').setTitle('新增参保人员 -- 有<'+aCount+">个新增参保人员需处理");
	bsCount4=aCount;
}
function countFail4(rs){
	odin.showErrorMessage(rs.mainMessage);
}
//业务005 重新经济核对人员==============================================================
function queryBS5(strSql){
	odin.loadPageGridWithQueryParams("grid5",{querySQL:strSql,sqlType:"SQL"});
	
	var params = {};
	params.querySQL = strSql;
	params.sqlType = "SQL";
	odin.commonQuery(params,countSucc5,countFail5,null);
}
function countSucc5(rs){
	var aCount="0"; 
	if(rs.data.totalCount!=""){
		aCount=rs.data.totalCount;
	}else{
		aCount="0";
	}
	Ext.getCmp('panel5').setTitle('重新经济核对家庭 -- 有<'+aCount+">个待经济核对家庭需处理");
	bsCount5=aCount;
}
function countFail5(rs){
	odin.showErrorMessage(rs.mainMessage);
}
function queryBS6(strSql){
	odin.loadPageGridWithQueryParams("grid6",{querySQL:strSql,sqlType:"SQL"});
	
	var params = {};
	params.querySQL = strSql;
	params.sqlType = "SQL";
	odin.commonQuery(params,countSucc6,countFail6,null);
}
function countSucc6(rs){
	var aCount="0"; 
	if(rs.data.totalCount!=""){
		aCount=rs.data.totalCount;
	}else{
		aCount="0";
	}
	Ext.getCmp('panel6').setTitle('信息分流 -- 有<'+aCount+">个已信息分流");
	bsCount6=aCount;
}
function countFail6(rs){
	odin.showErrorMessage(rs.mainMessage);
}

//业务004 享受待遇人员==============================================================
function queryBS7(strSql){
	odin.loadPageGridWithQueryParams("grid7",{querySQL:strSql,sqlType:"SQL"});
	
	var params = {};
	params.querySQL = strSql;
	params.sqlType = "SQL";
	odin.commonQuery(params,countSucc7,countFail7,null);
}
function countSucc7(rs){
	var aCount="0"; 
	if(rs.data.totalCount!=""){
		aCount=rs.data.totalCount;
	}else{
		aCount="0";
	}
	Ext.getCmp('panel7').setTitle('享受待遇人员 -- 有<'+aCount+">个享受待遇人员需处理");
	bsCount7=aCount;
}
function countFail7(rs){
	odin.showErrorMessage(rs.mainMessage);
}
//业务End==============================================================

function changeToUrl(value, params, record,rowIndex,colIndex,ds){
	   //document.all.rowIndex.value=rowIndex;
	   //document.all.colIndex.value=colIndex;
	   if(value!=""&&value!=null){
	      if(value.indexOf("|")>-1){
	          var arrUrl = value.split("|");
	          var strUrl ="";
	          for(var i = 0; i < arrUrl.length; i++){
	          	   
	               if(arrUrl[i].indexOf(":")>-1){
	                    var arrEvent = arrUrl[i].split(":");       
	                    if(i==0){                       
	                       strUrl ="<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }else{
	                       strUrl = strUrl +"/"+ "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }   
	               }
	          }
	          //alert(strUrl);
	          return strUrl;
	      }else{
	      	 if(value.indexOf(":")>-1){
		      	  var arrEvent = value.split(":");    
		          return "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	      	 }
	      }
	   }   
}

function showOriOpLog(opseno){
	try{
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		window.showModalDialog(src,'',"help:no;status:no;dialogWidth:50;dialogHeight:30");
	}catch(err){
		null;
	}
}

function takerecord(){
	var grid=Ext.getCmp("grid");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}

//显示1 ==============================================================
function loginfo1(){
	var record=takerecord1();
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/querybusiness/LogInfo.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:48;dialogHeight:25");
}
function takerecord1(){
	var grid=Ext.getCmp("grid1");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}
function queryinfo1(){
	var record=takerecord1();
	showOriOpLog(record.get("opseno"));
}
//显示2 ==============================================================
function loginfo2(){
	var record=takerecord2();
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/querybusiness/LogInfo.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:48;dialogHeight:25");
}
function takerecord2(){
	var grid=Ext.getCmp("grid2");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}
function queryinfo2(){
	var record=takerecord2();
	showOriOpLog(record.get("opseno"));
}
//显示3 ==============================================================
function loginfo3(){
	var record=takerecord3();
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/querybusiness/LogInfo.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:48;dialogHeight:25");
}
function takerecord3(){
	var grid=Ext.getCmp("grid3");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}
function queryinfo3(){
	var record=takerecord3();
	showOriOpLog(record.get("opseno"));
}
//显示4 ==============================================================
function loginfo4(){
	var record=takerecord4();
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/querybusiness/LogInfo.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:48;dialogHeight:25");
}
function takerecord4(){
	var grid=Ext.getCmp("grid4");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}
function queryinfo4(){
	var record=takerecord4();
	showOriOpLog(record.get("opseno"));
}
//显示5 ==============================================================
function loginfo5(){
	var record=takerecord5();
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/querybusiness/LogInfo.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:48;dialogHeight:25");
}
function takerecord5(){
	var grid=Ext.getCmp("grid5");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}
function queryinfo5(){
	var record=takerecord5();
	showOriOpLog(record.get("opseno"));
}
//显示6 ==============================================================
function loginfo6(){
	var record=takerecord6();
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/infoquery/InfoQuery.jsp?hkc001="+record.get("hkc001")+"&aac001="+record.get("aac001"),'',"help:no;status:no;dialogWidth:50;dialogHeight:40");
}
function takerecord6(){
	var grid=Ext.getCmp("grid6");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}
function queryinfo6(){
	var record=takerecord6();
	showOriOpLog(record.get("opseno"));
}

//显示7 ==============================================================
function loginfo7(){
	var record=takerecord7();
	var aac001 = record.data.aac001;
	var hkc001 = record.data.hkc001;
	daiyu(aac001,hkc001,daiyuSucc,null);	
}

function daiyuSucc(){
	LoadMe();
}

function takerecord7(){
	var grid=Ext.getCmp("grid7");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	return record;
}
function queryinfo7(){
	var record=takerecord7();
	showOriOpLog(record.get("opseno"));
}
//显示End ==============================================================

//查看村
function queryinfo(){
	var record=takerecord();
	showOriOpLog(record.get("opseno"));
}
//镇查看
function queryinfo_z(){
	var record=takerecord();
	showOriOpLog(record.get("opseno"));
}

//区查看
function queryinfo_q(){
	var record=takerecord();
	showOriOpLog(record.get("opseno"));
}

//提交
function auditinfo(){
	var record=takerecord();
	odin.loadPageInTab("2e0968b5f07a3dd12571bb3238b414fb","/pages/civilcheckmgmt/applyinfoaudit/OpenApplyInfoAuditAction.do?aac001="+record.get("aac001")+"",false,"");
}

//修改
function modifyinfo(){
	var record=takerecord();
	odin.loadPageInTab("5892bc5592160fc47221a52a0893765a","/pages/civilcheckmgmt/applyinfomodify/OpenApplyInfoModifyAction.do?aac001="+record.get("aac001")+"",true,"");
}

//分流信息
function flowinfo(){
	var record=takerecord();
	odin.loadPageInTab("6d08b47e354ade2512c25bd46888017c","/pages/civilcheckmgmt/flowinfo/OpenFlowInfoAction.do",true,"");
}

//确认单打印
function printinfo1(){
	var record=takerecord();
	odin.loadPageInTab("7847930d4b8e9dfc3fbfb4bb108d1ba7","/pages/civilcheckmgmt/querycheckinfo/OpenQueryCheckInfoAction.do",true,"");
}
//公示打印
function printinfo2(){
	var record=takerecord();
	odin.loadPageInTab("7847930d4b8e9dfc3fbfb4bb108d1ba7","/pages/civilcheckmgmt/querycheckinfo/OpenQueryCheckInfoAction.do",true,"");
}

function bidui(){
	var record=takerecord();
	odin.loadPageInTab("7847930d4b8e9dfc3fbfb4bb108d1ba7","/pages/civilcheckmgmt/querycheckinfo/OpenQueryCheckInfoAction.do",true,"");
}





