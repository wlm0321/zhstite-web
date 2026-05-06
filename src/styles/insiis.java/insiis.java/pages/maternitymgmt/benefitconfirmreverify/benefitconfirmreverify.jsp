<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育待遇复审</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/benefitconfirmreverify/SaveAction.do?method=save" method="post">
 
<script type="text/javascript" src="queryExpMasterStub.js"></script>
<script type="text/javascript" src="benefitconfirmreverify.js"></script>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:hidden   property="aaz216"/>
<odin:hidden   property="aaz218"/>
<odin:hidden   property="aaz217"/>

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
			 <odin:hidden property="akc021"/>
			 <odin:hidden property="biaoji"/>
			 <odin:hidden property="aac001"/>
		   </tr> 
		   <tr>	
		   <!--  <odin:select property="aka130" codeType="aka130" label="报销类型" filter="aaa102 in('41','42','43','44')" width="145"/>  -->			    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="ake010_str" label="审核时间段" size="9" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010_end" size="9" onchange="endDate(this)" />
						
					</tr>		
				</table>
			</td>	     		
		   </tr>
		    <tr>	
		    <odin:select property="aae016" codeType="aae016" label="复审状态" filter="aaa102 in('0','1')"  width="145"/> 			    					
			<odin:select property="auuser" codeType="AAE011" label="初审人"/> 
			<td colspan="3">
			
			</td>	     		
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
		<odin:gridSelectColJs name="aab019" codeType="AAB019"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="amc026" codeType="AMC026"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="amc024" codeType="AMC024"></odin:gridSelectColJs>		
		<odin:editgrid property="grid1" width="768" height="360" autoFill="false" title="报销费用信息"  rowDbClick="getOpsenoInfo">
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="aab001" />
		  <odin:gridDataCol name="aab004" />  
		  <odin:gridDataCol name="aab019" /> 
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" />  
		  <odin:gridDataCol name="aae135" />
		  <odin:gridDataCol name="aac004" /> 
		  <odin:gridDataCol name="amc020" />
          <odin:gridDataCol name="amc026" />
		  <odin:gridDataCol name="amc024" />
		  <odin:gridDataCol name="opseno" />	
		  <odin:gridDataCol name="aaz308" />
		  <odin:gridDataCol name="eac046" type="float" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		  <odin:gridColumn  header="选择" width="40" dataIndex="check" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="单位编码"  dataIndex="aab001" width="60"/>
		  <odin:gridColumn  header="单位名称"  dataIndex="aab004" width="120"/>
		  <odin:gridColumn  header="单位性质"  dataIndex="aab019" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
		  <odin:gridColumn  header="姓名" 	dataIndex="aac003" width="40"/>
		  <odin:gridColumn  header="身份证" dataIndex="aae135" width="120"/>
		  <odin:gridColumn  header="性别" 	dataIndex="aac004" editor="select" edited="false" width="40"/>
		  <odin:gridColumn  header="生育发生日期" dataIndex="amc020" width="80"/>
          <odin:gridColumn  header="生育津贴类别" dataIndex="amc026" editor="select" edited="false" width="80"/>
          <odin:gridColumn  header="生育医疗类别" dataIndex="amc024" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  hidden="true" header="日志ID" dataIndex="opseno"/>
		  <odin:gridColumn  hidden="true" header="事件ID" dataIndex="aaz308"/>
		  <odin:gridColumn  header="核对拨付金额" dataIndex="eac046"  isLast="true" width="80" />
		  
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
    <td width="40"><odin:button property="shtg" text="复审通过" handler ="save" /></td>   
   <!--  <td width="40"><odin:button property="shbtg" text="复审不通过" handler ="update" /></td>  -->
   </tr>
</table> 
</odin:form>
<script>
	Ext.onReady(function(){			
		 document.all.ake010_str.value=SysParam.sysdate.format('Y-m-d');
		 document.all.ake010_end.value=SysParam.sysdate.format('Y-m-d');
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
<tags:SysParam />

