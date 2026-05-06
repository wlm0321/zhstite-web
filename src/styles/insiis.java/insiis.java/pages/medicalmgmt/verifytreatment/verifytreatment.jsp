<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保待遇申请审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="verifytreatment.js"></script>
<script type="text/javascript" src="queryTreatmentStub.js"></script>
</head>
<body>
<odin:base> 
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/verifytreatment/SaveAction.do?method=save" method="post">

<odin:hidden property="flag"/>
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="akc021"/>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		<odin:hidden property="aaz107"/>
		   <tr>	
		        <td colspan="3">
							<table>
								<tr>
									<td width="60"></td>
									<odin:select property="aae044" hideTrigger="true"
										displayField="value" minChars="2" onchange="getInfo"
										url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
										editor="true" tpl="odin.showValueAndFilterCodeFtl" size="20"
										 label="申请医院">
									</odin:select>
									<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
								</tr>
							</table>
							</td>
			<td colspan="3">
				<table>
					<tr>
						<td>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td> <odin:dateEdit property="ake010_str" label=" 申请时间" size="12" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010_end" size="12" onchange="endDate(this)" />
					</tr>		
				</table>
			</td>	     		
		   </tr>
		    <tr>	
		         <odin:select property="aka083" codeType="aka083" label=" &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 申请业务类型" filter="aaa102 in( '33','32','41' )" size="17" /> 			    					
		
			    <td></td>	    					
		     <odin:select property="aae016" codeType="AAE016" label=" 审核状态" filter="aaa102 in('0','1','2')"  size="17" colspan="2"/> 		
	
				     		<td></td><td></td>
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
	  <odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>	
       <odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aka083" codeType="AKA083"></odin:gridSelectColJs>
		<odin:editgrid property="grid1" width="768" height="320" autoFill="false" title="待遇审核信息"  rowDbClick="doDbClick">
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check" />
		   <odin:gridDataCol name="aae016" />
		  <odin:gridDataCol name="aaz267" />
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" />  
		  <odin:gridDataCol name="aac004" /> 
		  <odin:gridDataCol name="aae140" /> 
		  <odin:gridDataCol name="eae020" /> 
		  <odin:gridDataCol name="aka083" />
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="aae031" />
		  <odin:gridDataCol name="aae011" />
		  <odin:gridDataCol name="aae036"  />
		  <odin:gridDataCol name="eae0201" /> 
		  <odin:gridDataCol name="eae0202" /> 
		  <odin:gridDataCol name="beizhu" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		  <odin:gridColumn header="选择" width="40" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
		 <odin:gridColumn  header="审核状态" dataIndex="aae016" editor="select" edited="false" width="60"/>
		  <odin:gridColumn  header="待遇申请ID" dataIndex="aaz267" hidden="true"/>
		 
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="65"/>
		   <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="75"/>
		  <odin:gridColumn  header="性别" dataIndex="aac004" editor="select" edited="false" width="50"/>
		  <odin:gridColumn  header="险种" dataIndex="aae140" editor="select" edited="false" hidden="true" width="70"/>
		  <odin:gridColumn  header="险种类型" dataIndex="eae020" editor="select" edited="false" width="70"/>
		  <odin:gridColumn  header="申请业务类型" dataIndex="aka083" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="生效时间"  dataIndex="aae030" width="80"/>   
		  <odin:gridColumn  header="失效时间"  dataIndex="aae031" width="80"/>
		  <odin:gridColumn  header="经办人"   hidden="true" dataIndex="aae011" width="65"/>
		  <odin:gridColumn  header="经办时间"  hidden="true" dataIndex="aae036" width="90"  />
		  <odin:gridColumn  header="生效时间人员类型" dataIndex="eae0201" hidden="true"/>
		  <odin:gridColumn  header="当前时间人员类型" dataIndex="eae0202" hidden="true"/>
		   <odin:gridColumn  header="备注"  dataIndex="beizhu" width="500" isLast="true"/>
		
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
	 	var date=SysParam.sysdate;
	 	 document.all.ake010_end.value=date.format('Y-m-d');
           date.setDate(date.getDate());
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010_str.value=sysdate;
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
<tags:SysParam/>

