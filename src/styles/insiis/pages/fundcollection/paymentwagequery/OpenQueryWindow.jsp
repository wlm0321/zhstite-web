<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位申报人员查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getPaymentWageParaInfoByAaz001Stub.js"></script>
</head>
<body>

<odin:hidden property="aaz001" value='<%=request.getParameter("aaz001")%>'/>
<odin:tab id="tab" width="100%" height="400">
   <odin:tabModel>
       <odin:tabItem title="已申报人员信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="未申报人员信息" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="tab1">
	   <odin:groupBox title="查询信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
			   <tr>
			       <odin:textEdit property="aac003_y" label="姓名"/>
		           <odin:textEdit property="aae135_y" label="身份证"/>
		           <td width="60"><odin:button text="查询" handler="query_y"/></td>
			   </tr>
		    </table>	
      </odin:groupBox>      
      <table><tr><td><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab2" className="">
	   <odin:groupBox title="查询信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
			   <tr>
			       <odin:textEdit property="aac003_w" label="姓名"/>
		           <odin:textEdit property="aae135_w" label="身份证"/>
		           <td width="60"><odin:button text="查询" handler="query_w"/></td>
			   </tr>
		    </table>	
      </odin:groupBox>   
      <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont> 
</odin:tab>

<odin:gridWithPagingTool property="person1" pageSize="30" width="530" height="300" url="/common/pageQueryAction.do?method=query" applyTo="gridDiv_grid1" autoFill="false" >
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aae012" />
			<odin:gridDataCol name="aac040" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="社保编码" width="80" dataIndex="eac001"  edited="false" />
			<odin:gridColumn header="姓名" width="70" dataIndex="aac003"  />
			<odin:gridColumn header="身份证" width="130" dataIndex="aae135" />
			<odin:gridColumn header="缴费基数" width="70" dataIndex="aic020" />
			<odin:gridColumn header="申报年月" width="70" dataIndex="aae012" />
			<odin:gridColumn header="工资" width="80" dataIndex="aac040" hidden="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:gridWithPagingTool>

<odin:gridWithPagingTool property="person2" pageSize="30" width="530" height="274" url="/common/pageQueryAction.do?method=query" applyTo="gridDiv_grid2" autoFill="false" >
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aac040" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="社保编码" width="80" dataIndex="eac001"  edited="false" />
			<odin:gridColumn header="姓名" width="70" dataIndex="aac003"  />
			<odin:gridColumn header="身份证" width="130" dataIndex="aae135" />
			<odin:gridColumn header="缴费基数" width="70" dataIndex="aic020" />
			<odin:gridColumn header="工资" width="80" dataIndex="aac040" hidden="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:gridWithPagingTool>
<tags:SysParam/>
<script>
    function query_y(){
	    var aaz001=document.all.aaz001.value;
	    var aac003=document.all.aac003_y.value;
	    var aae135=document.all.aae135_y.value;
	    var opym=SysParam.sysdate.format("Y").toString()+"00";
		var querySQL="select distinct a.eac001,a.aac003,a.aae135,c.aic020,c.aae012 from ac01 a,ac04 c"+
						 " where a.aac001=c.aac001 and c.aaz001="+aaz001+" and c.aae012>"+opym;
		if (aac003!=null&&aac003!=""){
			querySQL = querySQL +" and a.aac003 like '%"+aac003+"%'";
		}
		if (aae135!=null&&aae135!=""){
			querySQL = querySQL +" and a.aae135 like '%"+aae135+"%'";
		}		
		odin.loadPageGridWithQueryParams("person1",{querySQL:querySQL,sqlType:"SQL"});
    }
    function query_w(){
	    var aaz001=document.all.aaz001.value;
	    var aac003=document.all.aac003_w.value;
	    var aae135=document.all.aae135_w.value;
	   var opym=SysParam.sysdate.format("Y").toString()+"00";
	   var aae003=SysParam.sysdate.format("Y").toString()-1+"12";
	   //alert(opym+"--"+aae003);
        var querySQL="select distinct a.eac001,a.aac003,a.aae135,c.aic020 from ac01 a,ac43 c"+
						" where a.aac001=c.aac001 and c.eac002='0' and c.aaa115='1' and c.aae140 in('10','11') and c.aaz001="+aaz001+" and c.aae003="+aae003+
      						  " and not exists(select 1 from ac04 b where b.aac001=c.aac001 and b.aaz001=c.aaz001 and b.aae012>"+opym+")";
		if (aac003!=null&&aac003!=""){
			querySQL = querySQL +" and a.aac003 like '%"+aac003+"%'";
		}
		if (aae135!=null&&aae135!=""){
			querySQL = querySQL +" and a.aae135 like '%"+aae135+"%'";
		} 	
		odin.loadPageGridWithQueryParams("person2",{querySQL:querySQL,sqlType:"SQL"});
    }    
	Ext.onReady(function(){	
	    var aaz001 = '<%=request.getParameter("aaz001")%>';	  
	    if(aaz001!=null&&aaz001!=""&&aaz001!="null"){
		    var opym=SysParam.sysdate.format("Y").toString()+"00";
		    /*
			var querySQL="select distinct a.aac001,b.aac003,b.eac001,b.aae135,d.aic020,d.aae012,d.aac040 from ac20 a, ac01 b,ac02 c,"
			+" ac04 d where a.aac001=b.aac001 and a.aaz159=c.aaz159 and c.aac001=d.aac001 and a.aaz001=d.aaz001 and d.aae012>'"+opym+"' and "
			+" a.aaz001="+aaz001+" and (c.eac070='0' or c.eac070 is null) and c.aac008='1' and a.aac031='1'";
			*/
			var querySQL="select distinct a.eac001,a.aac003,a.aae135,c.aic020,c.aae012 from ac01 a,ac04 c"+
						 " where a.aac001=c.aac001 and c.aaz001="+aaz001+" and c.aae012>"+opym+
						 " order by a.eac001 ";
			odin.loadPageGridWithQueryParams("person1",{querySQL:querySQL,sqlType:"SQL"});
			/*
            var querySQL2="select distinct a.aac001,b.aac003,b.eac001,b.aae135,a.aic020 from ac20 a, ac01 b,ac02 c " +
                          " where  a.aac001=b.aac001 and a.aaz159=c.aaz159 and a.aaz001="+aaz001+" and (c.eac070='0' or c.eac070 is null)" + 
                          " and c.aac008='1' and a.aac031='1' and a.aae140 in ('10','11') " +
					      " and c.aac001 not in (select distinct aac001 from ac04 where aaz001="+aaz001+" and aae012>'"+opym+"')";	
			*/
			var aae003=SysParam.sysdate.format("Y").toString()-1+"12";
			var querySQL2="select distinct a.eac001,a.aac003,a.aae135,c.aic020 from ac01 a,ac43 c"+
						" where a.aac001=c.aac001 and c.eac002='0' and c.aaa115='1' and c.aae140 in('10','11') and c.aaz001="+aaz001+" and c.aae003="+aae003+
      						  " and not exists(select 1 from ac04 b where a.aac001=b.aac001 and b.aaz001=c.aaz001 and b.aae012>"+opym+")"+
						" order by a.eac001";
			odin.loadPageGridWithQueryParams("person2",{querySQL:querySQL2,sqlType:"SQL"});
	    }
	});
</script>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

