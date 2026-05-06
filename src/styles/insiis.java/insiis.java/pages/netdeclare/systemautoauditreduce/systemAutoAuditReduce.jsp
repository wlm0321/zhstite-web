<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>系统自动审核（人员减少查询）</title>
<odin:head />
</head>

<body>
<odin:base>
 
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="systemAutoAuditReduce.js"></script>

 <odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		       
       <odin:dateEdit property="aae002_bg" label="业务年月（开始）" size="30" required="true" onkeydown="doTab(this)" onblur="doTime(this)" />
 		<odin:dateEdit property="aae002_ed" label="业务年月（结束）" size="30"  required="true" onkeydown="doTab(this)" onblur="doAae031(this)" />		  
   </tr>
   <tr>	
   <odin:textEdit property="aae135" label="身份证"></odin:textEdit>
    <td  align="center" colspan="2"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
 

<odin:gridWithPagingTool property="grid1" autoFill="false" title="系统自动审核人员减少信息" url="/common/pageQueryAction.do?method=query"  
                         pageSize="100" width="768" height="400" >
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aac001"/>
  	<odin:gridDataCol name="aae002"/>
  	<odin:gridDataCol name="xx"/>
  	<odin:gridDataCol name="aac003"/>
  	<odin:gridDataCol name="aae135"/>
  	<odin:gridDataCol name="bz"/>
  	<odin:gridDataCol name="aaa121"/>
	<odin:gridDataCol name="aae011" />
	<odin:gridDataCol name="aae035" />
	<odin:gridDataCol name="aae216" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
	<odin:gridColumn  header="人员编号" dataIndex="aac001" width="80"  hidden="true"/>
	<odin:gridColumn  header="业务年月" dataIndex="aae002" width="80"  />
	<odin:gridColumn  header="提示信息" dataIndex="xx" width="80"  hidden="true"/>
	<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"  />
	<odin:gridColumn  header="身份证" dataIndex="aae135" width="140"  />
	<odin:gridColumn  header="养老补缴" dataIndex="bz" width="60"  hidden="true"/>
	<odin:gridColumn  header="业务类型" dataIndex="aaa121" width="80"  />
	<odin:gridColumn  header="经办人" dataIndex="aae011" width="80" />
	<odin:gridColumn  header="申报时间" dataIndex="aae035" width="90" hidden="true"/>
	<odin:gridColumn  header="审核时间" dataIndex="aae216" width="90" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:gridWithPagingTool>

<script type="text/javascript">
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}
Ext.onReady(function(){
	var date=SysParam.sysdate;
	document.all.aae002_bg.value=date. format('Y-m-d');
	document.all.aae002_ed.value=date.format('Y-m-d');

});

var g_username='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>



