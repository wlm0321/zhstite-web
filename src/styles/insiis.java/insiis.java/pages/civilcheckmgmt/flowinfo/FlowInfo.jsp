<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">  
<title>经济核对申请信息分流</title>
<odin:head/>  
<script type="text/javascript" src="FlowInfo.js"></script>
<script type="text/javascript" src="takeHK25Stub.js"></script>
<% 
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
	String description = SysUtil.getCacheCurrentUser().getUser().getDescription();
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
</script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<table> 
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="批量分流" handler="batchaudit" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar> 
<odin:form action="/com/insigma/siis/local/module/civilcheckmgmt/flowinfo/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/> 
<odin:hidden property="aae135"/> 
<odin:hidden property="infoList"/>
<odin:hidden property="flag"/>
<odin:hidden property="hkc142"/>
<odin:hidden property="hkc052"/>
<odin:gridSelectColJs name="hkc142" codeType="HKC142"></odin:gridSelectColJs>
<odin:editgrid property="grid" sm="cell" width="785" height="486" pageSize="20" url="/common/pageQueryAction.do?method=query" autoFill="false" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
 	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc142"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="title"/> 
	  <odin:gridDataCol name="aae011"/>
	  <odin:gridDataCol name="aae217"/>
	  <odin:gridDataCol name="aae012"/> 
	  <odin:gridDataCol name="bbb"/>
	  <odin:gridDataCol name="hkc052" isLast="true"/>
</odin:gridJsonDataModel> 
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  width="30" header="selectall" gridName="grid" dataIndex="check" edited="true" align="center" editor="checkbox" />
  	  <odin:gridColumn  header="浏览"  width="40" dataIndex="aaa" edited="false" align="center"/>
  	  <odin:gridColumn  header="业务影像" renderer="Openiman"  dataIndex="openiman" width="100"/> 
  	  <odin:gridColumn header="受理编号" dataIndex="ekc001" width="100"/>
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="60" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="137" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
  	  <odin:gridColumn  header="opseno" hidden="true" width="70" edited="false"  dataIndex="opseno" />
	  <odin:gridColumn  header="functionid" hidden="true" width="70"  dataIndex="functionid" edited="false"  />
	  <odin:gridColumn  header="title" hidden="true" width="80"  dataIndex="title" edited="false"/>
	  <odin:gridColumn  header="aae011" hidden="true" width="110" dataIndex="aae011" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办人"   width="80" dataIndex="aae012" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间"  width="100"  dataIndex="aae217"  edited="false"/>
	  <odin:gridColumn  header="操作"  width="40" dataIndex="bbb" edited="false" align="center"/>
	  <odin:gridColumn  header="退回原因"  width="150"  dataIndex="hkc052" editor="text" edited="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		 
</odin:editgrid>
</odin:form>
</odin:base>
<script> 
	Ext.onReady(function(){
		query();
	});
</script>
</body>
</html>

