<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保二次审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<script type="text/javascript" src="newpeople2SH.js"></script>
<script type="text/javascript" src="queryJBMasterStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/jbercish/SaveAction.do?method=save" method="post">
<odin:hidden   property="eae020"/>
<odin:hidden   property="aaz216"/>
<odin:hidden   property="aaz218"/>
<odin:hidden   property="aaz217"/>
<odin:hidden   property="flag"/>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		  
		   <tr>			
		   
			<td colspan="4">
				<table>
					<tr>
					
						<odin:dateEdit property="aae036_str" label="参保时间段" size="9" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="aae036_end" size="9" onchange="endDate(this)" />

					</tr>		
				</table>
									
			</td>
				<td>	<odin:checkbox property="biaoji" label="一次审核标志" style="display:none"></odin:checkbox></td>	     		
		   </tr>
     	
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		  
		</table> 
	</odin:groupBox> 
   </td>
</tr>	
</table>	
<odin:gridSelectColJs name="aae011" codeType="aae011"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aka130" codeType="AKA130"></odin:gridSelectColJs>	
		<odin:editgrid property="grid1" width="768" height="360" autoFill="false" title="待审核列表--双击查看详情"  rowDbClick="getOpsenoInfo">
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="digest" />
		  <odin:gridDataCol name="aae011" />
		    <odin:gridDataCol name="aae036" />
		  <odin:gridDataCol name="opseno" />
		   <odin:gridDataCol name="aac001" />
		   <odin:gridDataCol name="eac001" />
		      <odin:gridDataCol name="aac003" />
		      <odin:gridDataCol name="aae135" />
		  <odin:gridDataCol name="aaz002" type="float" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		  <odin:gridColumn header="选择" width="50"   header="selectall"  gridName="grid1"  dataIndex="check"  editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="人员ID" width="80" hidden="true" dataIndex="aac001"/>
		   <odin:gridColumn  header="姓名" width="80" dataIndex="aac003"/>
		    <odin:gridColumn  header="身份证" width="280" dataIndex="aae135"/>
		   <odin:gridColumn  header="社保编码" width="180" dataIndex="eac001"/>
		  <odin:gridColumn  header="摘要信息" dataIndex="digest" hidden="true" width="220"/>
		  <odin:gridColumn  header="经办人" dataIndex="aae011"    editor="select" codeType="aae011" edited="false" width="60"/>
		   <odin:gridColumn  header="经办时间" dataIndex="aae036" width="160"/>
		  <odin:gridColumn  hidden="true" header="日志ID" dataIndex="opseno"/>
		    
		  <odin:gridColumn  header="业务号" dataIndex="aaz002"  hidden="true"   isLast="true" width="80" />
		  
		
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
    <td width="40"><odin:button property="shtg" text="审核通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="审核不通过" handler ="update" /></td> 
   </tr>
</table> 
 </odin:form>
<script>
	Ext.onReady(function(){	
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.aae036_str.value=sysdate;
		 document.all.aae036_end.value=sysdate;
	});
</script>


</odin:base>
</body>
</html>

