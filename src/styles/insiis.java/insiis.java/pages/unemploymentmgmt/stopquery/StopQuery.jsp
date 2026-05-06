<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="StopQuery.js"></script>
<script type="text/javascript" src="findInfomationStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>C</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>

<odin:hidden property ="aac001"/>
		<odin:groupBox title="查询信息">		
			<tr>
				<td>
				<table>	
					<tr>
						<td><odin:textEdit property="ejc001" label="失业证号"/></td>																					
					    <td> <odin:dateEdit property="aa"  label="&nbsp&nbsp开始时间"  onchange="doChangeDate(this)"/> </td>	
						<td> <odin:dateEdit property="bb" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp结束时间"  onchange="doChangeDate(this)"/> </td>
					</tr>					
				</table>
				</td>
			</tr>
		</odin:groupBox>
<table width="100%" align="center" >
<odin:gridSelectColJs name="eje001" codeType="eje001"></odin:gridSelectColJs>
<tr>
	<td>	
	<odin:toolBar property="myToolBar1">
			<odin:separator />
				<odin:fill></odin:fill>  
			<odin:separator />
				<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
	</odin:toolBar>	

					
	<odin:editgrid property="list" title="单位人员信息"  topBarId="myToolBar1"   counting="true" grouping="true" groupCol="hz" forceNoScroll="true" autoFill="false" width="790" height="340">
		<odin:gridDataModel >
				<odin:gridDataCol name="hz" />
				<odin:gridDataCol name="ejc001" />
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="eae007"/>
				<odin:gridDataCol name="eae008"/>
				<odin:gridDataCol name="ajc097"/>
				<odin:gridDataCol name="ajc059"/>
				<odin:gridDataCol name="aab004"/>
				<odin:gridDataCol name="ejc007"/>
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				<odin:gridColumn  header="手册编号"  dataIndex="ejc001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>				
			    <odin:gridColumn  header="身份证号"  dataIndex="aae135" width="150"/>		
			   	<odin:gridColumn  header="起始年月"  dataIndex="eae007" width="80"  />
			    <odin:gridColumn  header="结束年月"  dataIndex="eae008" width="80"  />
			    <odin:gridColumn  header="已领月数"  dataIndex="ajc097" width="80" />	
			    <odin:gridColumn  header="剩余月数"  dataIndex="ajc059" width="80" />	
			    <odin:gridColumn  header="人员去向"  dataIndex="aab004" width="80"  />
			    <odin:gridColumn  header="录用时间"  dataIndex="ejc007" width="80"  />	
				<odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
     				   data:[]
   					 }
			</odin:gridJsonData>
	</odin:editgrid>
	</td>
</tr>	
</table>
<script>
	Ext.onReady(function(){
		document.all.aa.value=SysParam.sysdate.format('Y-m-d'); //默认设置页面	
		document.all.bb.value=SysParam.sysdate.format('Y-m-d'); //默认设置页面	
	
	});	
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

