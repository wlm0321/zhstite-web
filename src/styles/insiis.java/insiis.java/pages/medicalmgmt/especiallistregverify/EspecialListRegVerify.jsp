<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特药特检登记审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="EspecialListRegVerify.js"></script>
<script type="text/javascript" src="queryTreatmentStub.js"></script>
</head>
<body>
<odin:base> 
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especiallistregverify/SaveAction.do?method=save" method="post">
 
<table width="98%" >
			<tr>
				<td><odin:groupBox title="查询条件">
					<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
						<odin:tabLayOut />

						<tr>
							<odin:select property="aae044" hideTrigger="true"
								displayField="value" minChars="2" onchange="getInfo"
								url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
								editor="true" tpl="odin.showValueAndFilterCodeFtl" size="21"
								  label="申请医院">
							</odin:select>
							<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
							<td colspan="3">
							<table>
								<tr>
									<odin:dateEdit property="ake010_str" label=" 申请时间段 " size="12"
										onchange="startDate(this)" />
									<td nowrap>—</td>
									<odin:dateEdit property="ake010_end" size="12"
										onchange="endDate(this)" />
								</tr>
							</table>
							</td>
						</tr>
						<tr>
							<odin:select property="aae016" codeType="aae016" label="审核状态"
								size="17" />
							<td colspan="3"></td>
							<td align="left" colspan="1"><odin:button
								text="查询(<U>Q</U>)" handler="query" /></td>
						</tr>
						<tr>
						<odin:hidden property="aaz107" />
					</tr>
					<tr>
						<odin:hidden property="flag" />
					</tr>
					</table>
					
				</odin:groupBox></td>
			</tr>
</table>	
		<odin:gridSelectColJs name="aae044" codeType="akb020"></odin:gridSelectColJs>
		 
		<odin:editgrid property="grid1" width="768" height="320" autoFill="false" title="待遇审核信息"  rowDbClick="doDbClick">
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check" />
		  <odin:gridDataCol name="aaz308" />


      <odin:gridDataCol name="eac001" />
      <odin:gridDataCol name="aac003" />
      	  <odin:gridDataCol name="ake002" />
	  <odin:gridDataCol name="akc226" />
	  <odin:gridDataCol name="eke066" />	
         <odin:gridDataCol name="eke130" />
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="aaz267" />


	  <odin:gridDataCol name="akc030" />
	  <odin:gridDataCol name="eke072" />
	  <odin:gridDataCol name="aka121" />
	  <odin:gridDataCol name="aka120" />
 
	  <odin:gridDataCol name="aae127" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		  <odin:gridColumn header="选择" width="40" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="" hidden="true" dataIndex="aaz308" width="70"/>
	 
	  
	
	   <odin:gridColumn  header="姓名" dataIndex="aac003" width="70"/>
	   <odin:gridColumn  header="社保编码" dataIndex="eac001" width="70"/>
	   <odin:gridColumn  header="中心目录编码" dataIndex="ake001"   width="100"/>
	   <odin:gridColumn  header="中心目录名称" dataIndex="ake002"   width="120"/>
	   <odin:gridColumn  header="医院目录编码" dataIndex="ake005"   width="100"/>
	   <odin:gridColumn  header="医院目录名称" dataIndex="ake006"   width="100"/>
	  
	   <odin:gridColumn  header="申请数量" dataIndex="akc226" width="70"/>
	   <odin:gridEditColumn header="核准数量" dataIndex="eke066" editor="number"  edited="true" width="70"></odin:gridEditColumn>
	   <odin:gridColumn  header="申请日期" dataIndex="aae127"  width="70"/>
	  <odin:gridColumn   header="申请医院"  dataIndex="aae044" editor="select" edited="false" width="100"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="aaz267" width="100"/>
	  
	
	   <odin:gridColumn  header="申请原因" dataIndex="akc030"  width="100"/>
	   <odin:gridColumn  header="主治医生" dataIndex="eke072"  width="100"/>
	   <odin:gridColumn  header="就诊疾病" dataIndex="aka121" width="100"/>
	   <odin:gridColumn  header="疾病编码" dataIndex="aka120" width="100"/>
	  

	   <odin:gridColumn  header="申请日期" dataIndex="aae127" isLast="true" width="100"/>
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
		 document.all.ake010_str.value=sysdate;
		 document.all.ake010_end.value=sysdate;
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

