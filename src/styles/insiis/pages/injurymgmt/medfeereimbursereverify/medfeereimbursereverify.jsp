<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>报销复审</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<odin:form action="/com/insigma/siis/local/module/injurymgmt/medfeereimbursereverify/SaveAction.do?method=save" method="post">
 
<script type="text/javascript" src="queryExpMasterStub.js"></script>
<script type="text/javascript" src="medfeereimbursereverify.js"></script>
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
		   </tr> 
		   <tr>	
		    <odin:select property="aka130" codeType="aka130" label="报销类型" filter="aaa102 in('41','42','43','44')" width="145"/> 			    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="ake010_str" label="结算时间段" size="9" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010_end" size="9" onchange="endDate(this)" />
					</tr>		
				</table>
			</td>	     		
		   </tr>
		    <tr>	
		    <odin:select property="aae016" codeType="aae016" label="复审状态"   width="145"/> 
		    <odin:select property="eaz003" codeType="aae011" label="初审人" />			    					
			<td colspan="3">
			</td>	     		
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aka130" codeType="AKA130"></odin:gridSelectColJs>	
		<odin:editgrid property="grid1" width="768" height="360" autoFill="false" title="报销费用信息"  rowDbClick="getOpsenoInfo">
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" />  
		  <odin:gridDataCol name="aka130" /> 
		  <odin:gridDataCol name="aaz216" />
          <odin:gridDataCol name="aaz217" />
		  <odin:gridDataCol name="aaz218" />
		  <odin:gridDataCol name="aae044" />
		  <odin:gridDataCol name="ekc005" />
          <odin:gridDataCol name="eke060" />
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="aae031" />
		  <odin:gridDataCol name="akc253" />
          <odin:gridDataCol name="akb081" />
		  <odin:gridDataCol name="akc264" />
		  <odin:gridDataCol name="aaz216" />
		  <odin:gridDataCol name="aae283" />
		  <odin:gridDataCol name="opseno" />
		  <odin:gridDataCol name="aaz308" />
		  <odin:gridDataCol name="elc007" type="float" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		  <odin:gridColumn  header="选择" width="50" dataIndex="check" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
          <odin:gridColumn  header="医疗待遇类别" dataIndex="akc021" editor="select" edited="false" width="100"/>
		  <odin:gridColumn  header="报销类型" dataIndex="aka130" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="结算流水号" hidden="true" dataIndex="aaz216" width="80"/>
          <odin:gridColumn  header="医疗机构id"  hidden="true"  dataIndex="aaz217" width="80"/>
		  <odin:gridColumn  header="就诊医院" dataIndex="aae044" width="80"/>
		  <odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="80"/>
		  <odin:gridColumn  header="就诊开始时间"  dataIndex="aae030" width="80"/>
		  <odin:gridColumn  header="就诊结束时间"  dataIndex="aae031" width="80"/>
		  <odin:gridColumn  header="总费用"  dataIndex="akc264" width="80"/>
		  <odin:gridColumn  hidden="true"  header="乙类自负"  dataIndex="eke060" width="80"/>
		  <odin:gridColumn  header="自费费用"  dataIndex="akc253" width="80"/>
		  <odin:gridColumn  hidden="true"  header="可报费用"  dataIndex="akb081" width="80"/>
		  <odin:gridColumn  hidden="true" header="人员医疗结算ID" dataIndex="aaz216"/>
          <odin:gridColumn  hidden="true" header="人员医疗就诊ID" dataIndex="aaz218"/>
		  <odin:gridColumn  hidden="true" header="结算次序号" dataIndex="aae283"/>
		  <odin:gridColumn  hidden="true" header="日志ID" dataIndex="opseno"/>
		  <odin:gridColumn  hidden="true" header="事件ID" dataIndex="aaz308"/>
		  <odin:gridColumn  header="报销金额" dataIndex="elc007"  isLast="true" width="80" />
		  
		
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
    <td width="40"><odin:button property="shbtg" text="复审不通过" handler ="update" /></td> 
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

