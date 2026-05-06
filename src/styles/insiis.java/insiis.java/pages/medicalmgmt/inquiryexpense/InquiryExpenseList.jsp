<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居民医保调查查询调整模块</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="InquiryExpense.js"></script>
<script type="text/javascript" src="getPersonInquiryInfoStub.js"></script>
</head>
<body>
<odin:base> 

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
			<odin:select property="aka130" codeType="aka130" label="报销类型" filter="aaa102 in('15','18','21','16','17','23','25','24')" width="145"/> 			    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="aae036bg" label="开始调查时间段" size="9" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="aae036ed" size="9" onchange="endDate(this)" />
					</tr>
				</table>
			</td>
		</tr>
	    <tr>
	 		<odin:select property="aae016" label="调查状态" data="['0','调查中'],['1','调查结束']" editor="false" value="0" width="145" />			    					
			<td colspan="3">
			</td>
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler="query" /></td>
	    </tr>
	  </table>
	</odin:groupBox> 
  </td>
</tr>	
</table>

<odin:gridSelectColJs name="eab004" codeType="EAB004"></odin:gridSelectColJs>
<odin:editgrid property="grid1" width="768" height="360" autoFill="false" title="调查列表" sm="cell" bbarId="pagetoolbar"
	url="/common/pageQueryAction.do?method=query" pageSize="200" width="768" height="320" rowDbClick="doDbClick">
	<odin:gridJsonDataModel>
	  	<odin:gridDataCol name="eaz032" />
	  	<odin:gridDataCol name="aac001" />
	  	<odin:gridDataCol name="ekc001" />
	  	<odin:gridDataCol name="eac001" />
	  	<odin:gridDataCol name="aac003" />
	  	<odin:gridDataCol name="aae135" />
	  	<odin:gridDataCol name="aae016s" />
	  	<odin:gridDataCol name="aae016" />
	  	<odin:gridDataCol name="eab004" />
	  	<odin:gridDataCol name="eab001" />
	  	<odin:gridDataCol name="eab002" />
	  	<odin:gridDataCol name="eab003" />
	  	<odin:gridDataCol name="aae013" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
		<odin:gridColumn  header="调查ID" dataIndex="eaz032" hidden="true" width="80" />
		<odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true" width="80" />
		<odin:gridColumn  header="受理编号" dataIndex="ekc001" width="80" />
		<odin:gridColumn  header="社保编码" dataIndex="eac001" editor="text" edited="true" width="80" />
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="80" />
		<odin:gridColumn  header="身份证" dataIndex="aae135" editor="text" edited="true" width="135" />
		<odin:gridColumn  header="调查状态" dataIndex="aae016s" width="80" />
		<odin:gridColumn  header="调查状态" dataIndex="aae016" hidden="true" width="80" />
		<odin:gridColumn  header="调查重点" dataIndex="eab001" width="300" />
		<odin:gridColumn  header="调查结果" dataIndex="eab004" hidden="true" width="80" />
		<odin:gridColumn  header="调查经过及分析" dataIndex="eab002" hidden="true" width="80" />
		<odin:gridColumn  header="调查结论" dataIndex="eab003" hidden="true" width="80" />
		<odin:gridColumn  header="备注" dataIndex="aae013" width="80" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>	
	</odin:editgrid>

<script>
	Ext.onReady(function(){
		var date=SysParam.sysdate;
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);	
		var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;	
		document.all.aae036bg.value=sysdate;	
		document.all.aae036ed.value=sysdate;
	});
</script>
</odin:base>
</body>
<tags:SysParam/>
</html>

