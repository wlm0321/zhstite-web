<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<%
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
	String description = SysUtil.getCacheCurrentUser().getUser().getDescription();
	String operatorname = SysUtil.getCacheCurrentUser().getUser().getOperatorname();
	//System.out.println(userid);
    if(userid ==null){%>
    	<script type="text/javascript">
    		alert('登陆超时，请重新登陆！');
    	</script>
<%   	response.sendRedirect(request.getContextPath()+"/ReLogon.jsp");
    }
%>
<script type="text/javascript">
var userid="<%=userid%>";
var description="<%=description%>";
var operatorname="<%=operatorname%>";
</script>
<title>低保证打印</title>
<odin:head/>
<script type="text/javascript" src="LowGuaranteePrint.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/civilmgmt/lowguaranteeprint/UpdatePrintLogAction.do?method=updatePrintLog" method="post">
<tags:CivilInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<!-- odin:buttonForToolBar  text="打印" handler="printall" iconCls="iconToolBarBtnPrint"/-->
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="infoList"/>
<odin:hidden property="flag"/>
<odin:gridWithPagingTool property="grid"  sm="cell" width="786" url="/common/pageQueryAction.do?method=query" height="554" autoFill="false"  >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
 	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aac001u"/>
	  <odin:gridDataCol name="hkc001u"/>
	  <odin:gridDataCol name="aac003u"/>
	  <odin:gridDataCol name="aae135u"/> 
	  <odin:gridDataCol name="hkc323"/>
	  <odin:gridDataCol name="hkc324" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  width="30" header="selectall" gridName="grid" edited="true" dataIndex="check" align="center" editor="checkbox" />
  	  <odin:gridColumn  header="操作"  width="80" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001u" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001u" />
  	  <odin:gridColumn  header="姓名" width="80" edited="false" dataIndex="aac003u" />
  	  <odin:gridColumn  header="身份证" width="150" edited="false" dataIndex="aae135u" />
	  <odin:gridColumn  header="打印次数"  width="70"  dataIndex="hkc323"  edited="false" align="center"/>
	  <odin:gridColumn  header="最后打印时间"   width="150" dataIndex="hkc324" edited="false"  edited="false" isLast="true"/>
	  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
		query();
	});
</script>
</body>
</html>

