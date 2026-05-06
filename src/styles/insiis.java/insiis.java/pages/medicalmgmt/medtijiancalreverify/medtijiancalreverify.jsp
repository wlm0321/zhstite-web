<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>基本医疗体检发放复核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<tags:SysParam/>
</head>
<body>
<odin:base> 
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	 	 
	 <odin:buttonForToolBar text="打印(<U>C</U>)" handler="print1"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<script type="text/javascript" src="medtijiancalreverify.js"></script>
<script type="text/javascript" src="queryByRetypeStub.js"></script>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medtijiancalreverify/SaveRetypeAction.do?method=saveRetype">
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		    <tr>	
		      <odin:textEdit property="eke054" label="年度" required="true" />
		      <odin:select  property="eke084" label="发放方式"  value='1'  codeType="eke084"  filter=" aaa102 in (1,2,3)"  />
 
		      <odin:select property="aae016" codeType="aae016" label="复审状态" required="true" width="145"   filter=" aaa102 not in ('2','3')" /> 			    					   		
			  
		    </tr>
		    		<tr> 
		    <tags:BasicPeopleInfoSimple inputWidth="160"/>
   			<odin:select property="akc021" label="人员类别"   codeType="akc021" filter=" aaa102  like '4%'  "  size="21" /> 
 			<td align="left" colspan="1"><td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
 		</tr>
 		    <odin:hidden property="aac003" />
   			<odin:hidden property="aae135" />
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
<odin:hidden property="falg" />
<odin:gridSelectColJs name="akc021" codeType="akc021"/>
<odin:gridSelectColJs name="eke084" codeType="eke084"/>	
<odin:editgrid property="grid1" autoFill="false" title="基本医疗体检信息" width="778" height="300" 
bbarId="pagetoolbar" isFirstLoadData="true" url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel>
   <odin:gridDataCol name="check"/>
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac003"/>
   <odin:gridDataCol name="aab004"/>
   <odin:gridDataCol name="akc021"/>
   <odin:gridDataCol name="eke083"/>
   <odin:gridDataCol name="eke084"/>
   <odin:gridDataCol name="aaz308"/>
   <odin:gridDataCol name="aaz002"/>
   <odin:gridDataCol name="aac001" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001"   edited="true" editor="text"  width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
  <odin:gridColumn  header="单位" dataIndex="aab004"  width="100"/>
  <odin:gridColumn  header="档次" dataIndex="akc021" editor="select" edited="false" width="105"/>
  <odin:gridColumn  header="应发体检费" dataIndex="eke083" edited="true" width="100"/>
  <odin:gridColumn  header="发放方式" dataIndex="eke084" editor="select" edited="false"width="120"/>
  <odin:gridColumn  header="人员事件ID" dataIndex="aaz308"  width="80" hidden="true"/>
  <odin:gridColumn  header="业务日志ID" dataIndex="aaz002" width="80" hidden="true" />
  <odin:gridColumn  header="人员ID" dataIndex="aac001"  width="80" hidden="true"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button property="shtg" text="复核通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="复核不通过" handler ="update" /></td> 
   </tr>
</table> 
</odin:form>
<script>
	Ext.onReady(function(){
		odin.setSelectValue("aae016","0");	
		
	var date=SysParam.sysdate;
  
  document.all.eke054.value=date.format('Y');
	});
</script>
</odin:base>
</body>
</html>

