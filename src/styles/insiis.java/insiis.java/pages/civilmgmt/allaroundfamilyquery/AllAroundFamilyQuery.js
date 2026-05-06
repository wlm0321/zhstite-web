var arrayStore = new Array(); 
var fileNameSim = "低保人员信息导出";
var sheetNameSim ="低保人员信息导出";
var querySQLSim = "";



/**
 * 查询
 */
function query(){
	var eae031=document.all.eae031.value;
	var filter=document.all.filter.value;
	if(eae031!=null&&eae031!=""){
		filter=filter+" and "+eae031;
	}
	queryList(filter);	
}

//简易查询条件 
function filterChange(){
	var aab301=document.all.aab301.value;
	var eab009=document.all.eab009.value;
	var eab030=document.all.eab030.value;
	
	var hkc023=document.all.hkc023.value;//与申请家庭关系
    var hkc072=document.all.hkc072.value;//与户主关系
    var hkc073=document.all.hkc073.value;//户口性质
	var hkc029=document.all.hkc029.value;//特殊类别
    var hkc025=document.all.hkc025.value;//职业状态
	var hkc027=document.all.hkc027.value;//婚姻状态
    var hkc028=document.all.hkc028.value;//健康状态
    var hkc168=document.all.hkc168.value;//残疾等级
    var aac011=document.all.aac011.value;//文化程度
    var hkc030=document.all.hkc030.value;//政治面貌
    var hkc034=document.all.hkc034.value;//是否享受医保
    var hkc033=document.all.hkc033.value;//医保类型
    var cfry=document.all.cfry.value;//是否重复人员
    var jzlb=document.all.jzlb.value;

	var filter="";
	if(aab301!=null&&aab301!=""){
		filter=" and hkc1.aab301='"+aab301+"'";
	}
	if(eab009!=null&&eab009!=""){
		filter=filter+" and hkc1.eab009='"+eab009+"'";
	}
	if(eab030!=null&&eab030!=""){
		filter=filter+" and hkc1.eab030='"+eab030+"'";
	}
	if(hkc023!=null&&hkc023!=""){
		filter=filter+" and hkc2.hkc023='"+hkc023+"'";
	}
	if(hkc072!=null&&hkc072!=""){
		filter=filter+" and hkc2.hkc072='"+hkc072+"'";
	}
	if(hkc073!=null&&hkc073!=""){
		filter=filter+" and hkc2.hkc073='"+hkc073+"'";
	}
	if(hkc029!=null&&hkc029!=""){
		filter=filter+" and hkc2.hkc029='"+hkc029+"'";
	}
	if(hkc025!=null&&hkc025!=""){
		filter=filter+" and hkc2.hkc025='"+hkc025+"'";
	}
	if(hkc027!=null&&hkc027!=""){
		filter=filter+" and hkc2.hkc027='"+hkc027+"'";
	}
	if(hkc028!=null&&hkc028!=""){
		filter=filter+" and hkc2.hkc028='"+hkc028+"'";
	}
	if(hkc168!=null&&hkc168!=""){
		filter=filter+" and hkc2.hkc168='"+hkc168+"'";
	}
	if(aac011!=null&&aac011!=""){
		filter=filter+" and hkc2.aac011='"+aac011+"'";
	}
	if(hkc030!=null&&hkc030!=""){
		filter=filter+" and hkc2.hkc030='"+hkc030+"'";
	}
	if(hkc034!=null&&hkc034!=""){
		filter=filter+" and hkc2.hkc034='"+hkc034+"'";
	}
	if(hkc033!=null&&hkc033!=""){
		filter=filter+" and hkc2.hkc033='"+hkc033+"'";
	}
	if(jzlb!=null&&jzlb!=""){
		if(jzlb=="0"){//为低保
			filter=filter+" and hkc1.hkc009 in('1','2') ";
		}else if(jzlb=="1"){
			filter=filter+" and hkc1.hkc009 in('3','4') ";
		}else{
			filter=filter+" and hkc1.hkc009 in('5','6') ";
		}
	}
	if(cfry!=null&&cfry!=""){
		if(cfry=="1"){
			filter=filter+" and hkc2.aac001 in(select aac001 from hkc2 group by aac001 having count(aac001)>1)";
		}else{
			filter=filter+" and hkc2.aac001 not in(select aac001 from hkc2 group by aac001 having count(aac001)>1)";
		}
	}
	document.all.filter.value=filter;
}

var tab=null;
function beforeTabChange(tabPanel,newTab,currentTab){
    if(newTab.getId()=="tab2"){//操作日志信息
    	var oldaac001=document.all.oldaac001.value;
    	var aac001=document.all.aac001.value;
        tab="tab2";
        if(aac001!=null&&aac001!=""){
        	doSelect(aac001);
        }
    }   
    if(newTab.getId()=="tab3"){//家庭成员信息
    	var oldaac001=document.all.oldaac001.value;
    	var hkc001=document.all.hkc001.value;
        tab="tab3";
        if(hkc001!=null&&hkc001!=""){
        	iframe.location.href=contextPath+"/pages/civilmgmt/allaroundquery/FamilyInfo.jsp?hkc001="+hkc001;
        }else{
        	iframe.location.href=contextPath+"/pages/civilmgmt/allaroundquery/FamilyInfo.jsp?hkc001=-1";
        }
    }    
    
}

function doquery(grid,rowIndex,e){
	//alert(rowIndex);
	var aac001=grid.store.data.itemAt(rowIndex).get("aac001h");
	var hkc001=grid.store.data.itemAt(rowIndex).get("hkc001");
	doSelect(aac001);
	document.all.hkc001.value=hkc001;
	//takeFamilyInfo(hkc001);
}

function selectquery(record){
	var aac001=record.aac001;
	
	//通过家庭成员查询时,不显示个人信息
	//queryList(" and hkc1.aac001="+aac001);
	//通过家庭成员查询时,只显示个人信息
	//queryList(" and (hkc1.aac001="+aac001+" or hkc2.aac001="+aac001+")");
	//通过家庭成员查询时,显示该户所有人员信息.
	queryList(" and (hkc1.aac001="+aac001+" or hkc1.aac001 in (select aac001 from hkc1 where hkc001 in (select hkc001 from hkc2 a where (a.hkc305 is null or a.hkc305!='0') and a.aac001 ="+aac001+") and aae100='1'))");
	doSelect(aac001);
}

function doSelect(aac001){
	document.all.aac001.value=aac001;
	takeHK25(aac001,takeHk25Succ,takeHkFail);
}

//获取低保核对申请未审核信息
function takeHk25Succ(response){
	var list=response.data;
	var grid=Ext.getCmp('grid2').store;
	var data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		data[i]=new Ext.data.Record({});
		var d=response.data[i].aae217;
		var d1= new Date(d.time);
		data[i].data.aac001=response.data[i].aac001;
		data[i].data.hkc001=response.data[i].hkc001;
		data[i].data.opseno=response.data[i].opseno;
		data[i].data.functionid=response.data[i].functionid;
		data[i].data.title=response.data[i].title;
		data[i].data.aae011=response.data[i].aae011;
		//alert(d1.toString());
		data[i].data.aae217=d1.getYear()+"-"+(d1.getMonth()+1)+"-"+d1.getDate()+" "+d1.getHours()+":"+d1.getMinutes()+":"+d1.getSeconds();
		data[i].data.aae012=response.data[i].aae012;
		data[i].data.aac003=response.data[i].aac003;
		data[i].data.aae135=response.data[i].aae135;
		
	}
	grid.removeAll();
	grid.add(data);
}

function takeHkFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

/**
 * 打开条件设定，设定好条件直接查询
 */
function openSetFilter(){
	var filter=document.all.filter.value;
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/allaroundfamilyquery/SetFilter.jsp?eae003=81",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
	
		//alert(rs);
	if(rs!=null){
		
		if(rs.eae031!=null&&rs.eae031!=""){
			filter=filter+" and "+rs.eae031;
		}
		document.all.eae031.value=rs.eae031;
		queryList(filter);
		arrayStore = rs.listData;
		
		var oweStore=Ext.getCmp("list1").store;
  		var listData=new Array(arrayStore.length);	
  		for(i=0;i<arrayStore.length;i++){
            listData[i] = new Ext.data.Record({});
            listData[i].data.lbrackrt=arrayStore[i].data.lbrackrt;
	  		listData[i].data.field=arrayStore[i].data.field;
	  		listData[i].data.operator=arrayStore[i].data.operator;
	  		listData[i].data.value=arrayStore[i].data.value;
	  		listData[i].data.values=arrayStore[i].data.values;
	  		listData[i].data.rbracket=arrayStore[i].data.rbracket;
	  		listData[i].data.logic=arrayStore[i].data.logic;	
	  		listData[i].data.aaa100=arrayStore[i].data.aaa100;	
        }
      
		oweStore.removeAll();
  		oweStore.add(listData);	
		
		
	}
	
}

function queryList(filter){
	var sql="select hkc2.aac001,hkc1.aac001 aac001h,hkc2.hkc001,hkc1.hkc070,hkc1.hkc071,ac01.aac003,ac01.aae135,hkc1.hkc188,hkc1.aab301,hkc1.eab009,hkc1.eab030,hkc1.hkc009,hkc2.hkc023,hkc2.hkc072,hkc2.hkc073," +
				" hkc2.hkc029,hkc2.hkc025,hkc2.hkc027,hkc2.hkc028,hkc2.hkc168,hkc2.hkc167,hkc2.aac011,hkc2.hkc030,hkc2.hkc034,hkc2.hkc033,hkc2.eac149  " +
				" from Hkc2 ,Ac01 ,Hkc1 " +
				" where hkc2.hkc001=hkc1.hkc001 and hkc1.aae100='1' and hkc2.aac001=ac01.aac001  and ( hkc2.hkc305 is null or hkc2.hkc305!='0') ";
		
	sql=sql+filter+" order by hkc1.hkc070,hkc1.hkc071,ac01.aae135";
	
	querySQLSim="select hkc1.hkc070 户主姓名,hkc1.hkc071 户主身份证,ac01.aac003  姓名,ac01.aae135 身份证,hkc1.hkc188 低保证号,Sbp_Public.f_Get_Codeview('AAB301',hkc1.aab301) 所属区,Sbp_Public.f_Get_Codeview('EAB009',hkc1.eab009) 镇街道," +
			    " Sbp_Public.f_Get_Codeview('EAB030',hkc1.eab030) 村社区,Sbp_Public.f_Get_Codeview('HKC009',hkc1.hkc009) 申请类别,Sbp_Public.f_Get_Codeview('HKC023',hkc2.hkc023) 与申请家庭关系," +
			    " Sbp_Public.f_Get_Codeview('AAE144',hkc2.hkc072) 与户主关系,Sbp_Public.f_Get_Codeview('HKC073',hkc2.hkc073) 户口性质," +
				" Sbp_Public.f_Get_Codeview('HKC029',hkc2.hkc029) 特殊类别,Sbp_Public.f_Get_Codeview('HKC025',hkc2.hkc025) 职业状态," +
				" Sbp_Public.f_Get_Codeview('AAC017',hkc2.hkc027) 婚姻状态,Sbp_Public.f_Get_Codeview('HKC028',hkc2.hkc028) 健康状态," +
				" Sbp_Public.f_Get_Codeview('HKC168',hkc2.hkc168) 残疾等级,hkc2.hkc167 残疾证号," +
				" Sbp_Public.f_Get_Codeview('AAC011',hkc2.aac011) 文化程度,Sbp_Public.f_Get_Codeview('HKC030',hkc2.hkc030) 政治面貌, " +
				" Sbp_Public.f_Get_Codeview('HKC034',hkc2.hkc034) 是否享受医保,Sbp_Public.f_Get_Codeview('HKC033',hkc2.hkc033) 医保类型, " +
				" hkc2.eac149 医保卡号 "+
				" from Hkc2 ,Ac01 ,Hkc1 " +
				" where hkc2.hkc001=hkc1.hkc001 and hkc1.aae100='1' and hkc2.aac001=ac01.aac001  and (hkc2.hkc305 is null or hkc2.hkc305!='0')  "+ filter +" order by hkc1.hkc070,hkc1.hkc071,ac01.aae135";
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	
	var hzssl="select " +
				" nvl(sum(nvl(hkc1.hkc014,0)),0),nvl(sum(nvl(hkc1.hkc176,0)),0),0 " +
				" from Hkc2 ,Ac01 ,Hkc1 " +
				" where hkc2.hkc001=hkc1.hkc001 and hkc1.aae100='1' and hkc2.aac001=ac01.aac001 and (hkc2.hkc305 is null or hkc2.hkc305!='0') ";
		hzssl=hzssl+filter;
//		odin.alert(hzssl);
	//计算查询列表的汇总信息			
	calc(hzssl,calcSucc,null);
}


function calcSucc(response){
	if(response!=null){
		document.all.hkc014.value=response.data.hkc014;
		document.all.hkc176.value=response.data.hkc176;
		document.all.hkc077.value=response.data.hkc077;
	}
}

//////////////////获取业务的操作日志////////////////////////////
function getChangeInfo(grid,rowIndex,e){
    var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
    showOriOpLog(opseno);
}

///////////////////界面还原///////////////////////////
function showOriOpLog(opseno){
	var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
	
	var aid="orioplog";
	var atitle="界面还原";
	var tabs=top.main.tabs;
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
	top.main.addTab(atitle,aid,src);
}

/*//////////////////获取业务的操作日志////////////////////////////
function getChangeInfo(grid,rowIndex,e){
   
    var aac001=grid.store.data.itemAt(rowIndex).get("aac001");
    if(aac001==''|| aac001==0){
    	odin.alert('不存在该人员！');
    	return;
    }
    //弹出业务日志信息框
    var tabs=top.main;
    var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/allaroundquery/LogInfoList.jsp?aac001="+aac001,tabs,"help:no;status:no;dialogWidth:38;dialogHeight:20");
}
*/

////////////////////设置超链接///////////////////////////  
function changeToUrl(value, params, record,rowIndex,colIndex,ds){
   var aaz216=record.data.aaz216;
   if(value!=""&&value!=null){
      return "<a href='javascript:openWindow2("+aaz216+");'>"+value+"</a>";
   }   
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
    filterChange();
   	odin.loadDataForSelectStore('eab009','EAB009',aab301," aaa102 not in('102','104','106','107','203') ",true);
}

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	//alert(eab009);
	var eab009=document.all.eab009.value;
	
	filterChange();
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
function expPersonInfo(){
	var grid=Ext.getCmp("grid").store;
	if(grid==null||grid.length<=0){
		alert("没有可导出的数据！");
		return false;
	}		
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}	 

//获取低保人员的家庭成员信息
function takeFamilyInfo(hkc001){
	if(hkc001!=null&&hkc001!=""){
		checkFamilyInfo(hkc001,takeFamilyInfoSucc,null);
	}
}

function takeFamilyInfoSucc(response){
	//alert('121');
	var list=response.data;
	if(list!=null){
		var grid=Ext.getCmp('grid3').store;
		//alert(response.data[0].aac003);
		var hkc2_list=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			hkc2_list[i]=new Ext.data.Record({});
			hkc2_list[i].data.aac001=response.data[i].aac001;
			hkc2_list[i].data.hkc070=response.data[i].hkc070;
			hkc2_list[i].data.hkc071=response.data[i].hkc071;
	  		hkc2_list[i].data.hkc023=response.data[i].hkc023;
	  		hkc2_list[i].data.aae144=response.data[i].hkc072;
	  		hkc2_list[i].data.aac003=response.data[i].aac003;
	  		hkc2_list[i].data.aae135=response.data[i].aae135;
	  		hkc2_list[i].data.age=response.data[i].age;
	  		var aac006=response.data[i].aac006;
	  		if(aac006!=""){
	  			hkc2_list[i].data.aac006=aac006.substring(0,4)+"-"+aac006.substring(4,6)+"-"+aac006.substring(6,8);
	  		}
	  		//alert(response.data.hkc2Data[i].aac006);
	  		hkc2_list[i].data.aac004=response.data[i].aac004;
	  		hkc2_list[i].data.hkc073=response.data[i].hkc073;
	  		hkc2_list[i].data.hkc026=response.data[i].hkc026;
	  		hkc2_list[i].data.hkc025=response.data[i].hkc025;
	  		hkc2_list[i].data.hkc027=response.data[i].hkc027;
	  		hkc2_list[i].data.hkc028=response.data[i].hkc028;
	  		hkc2_list[i].data.hkc029=response.data[i].hkc029;
	  		hkc2_list[i].data.aac011=response.data[i].aac011;
	  		hkc2_list[i].data.hkc030=response.data[i].hkc030;
	  		hkc2_list[i].data.hkc031=response.data[i].hkc031;
	  		hkc2_list[i].data.aae044=response.data[i].aae044;
	  		hkc2_list[i].data.hkc032=response.data[i].hkc032;
	  		hkc2_list[i].data.hkc033=response.data[i].hkc033;
	  		hkc2_list[i].data.eac149=response.data[i].eac149;
	  		hkc2_list[i].data.hkc034=response.data[i].hkc034;
	  		hkc2_list[i].data.hkc167=response.data[i].hkc167;
	  		hkc2_list[i].data.hkc168=response.data[i].hkc168;
			
		}
		grid.removeAll();
		grid.add(hkc2_list);
	}
}
   


