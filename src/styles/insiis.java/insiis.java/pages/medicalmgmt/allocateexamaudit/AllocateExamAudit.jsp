<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%> 
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保体检审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="allocateexamaudit.js"></script>
<script type="text/javascript" src="queryTreatmentStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allocateexamaudit/DoAuditAction.do?method=doAudit" method="post">
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:hidden property="flag"/>
<odin:hidden property="akc021"/>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>   
			 <tags:BasicPeopleInfoSimple />
			 <odin:textEdit property="aac003" label="姓名" /> 
			 <odin:textEdit property="aae135" label="身份证" />
		   </tr> 
		   <tr>	
		    <odin:select property="aae016" codeType="AAE016" label="审核状态" filter="aaa102 in('0','1','2')" required="true" width="145"/> 		    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="ake010str" label=" 申请时间段 " size="10" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010end" size="10" onchange="endDate(this)" />
					</tr>	
				</table>
			</td>	
			
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>		
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
<odin:hidden property="grid1Data" />	
<odin:gridSelectColJs name="aac004" codeType="aac004" />
<odin:gridSelectColJs name="aae016" codeType="aae016" />
<odin:gridWithPagingTool property="grid1" autoFill="false" title="体检名单" url="/common/pageQueryAction.do?method=query"  pageSize="250"  width="780" height="360">
<odin:gridJsonDataModel root="data" totalProperty="totalCount">
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="ekz033" /> 
  <odin:gridDataCol name="aae016" /> 
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="ekz044" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="ID"  dataIndex="ekz033" hidden="true"/>
  <odin:gridColumn  header="审核状态" dataIndex="aae016" codeType="aae016" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="医保年度" dataIndex="aae001" width="60"/>
  <odin:gridColumn  header="人员ID"  dataIndex="aac001" hidden="true" />
  <odin:gridColumn  header="社保编码" dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="姓名"    dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="身份证"   dataIndex="aae135" width="120"/>
  <odin:gridColumn  header="性别" dataIndex="aac004" codeType="aac004" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="享受标准" dataIndex="ekz044"   width="60"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011"   width="60"/>
  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>

		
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
   </tr>
</table> 
</odin:form>
<script>
	Ext.onReady(function(){	
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010str.value=sysdate;
		 document.all.ake010end.value=sysdate;
	});
</script>
<script>
	Ext.onReady(function(){
		odin.setSelectValue("aae016","0");	
	});
</script>
</odin:base>
</body>
</html>

