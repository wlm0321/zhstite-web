<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>代发人员登记</title>
<odin:head/>

<script type="text/javascript" src="zhuanyishoulirizhi.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>

</head>
<body>
<odin:base>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true" fn="doQuery_yl" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo  onPersonSelected="canBenefitPause"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="查询" handler="doQuery_yl"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/agentgrant/register/SaveAction.do?method=save" method="post">
	<odin:hidden property="saveDate"/>
	<odin:hidden property="rizhi"/>
</odin:form>
<table width="100%" align="center" >
<tr>
	<td>
	   <odin:groupBox title="查询条件">
		   	<table width="98%"  cellpadding="0" cellspacing="0" >	
		   	<odin:tabLayOut/>	   	
		   		<tr>					
					<odin:dateEdit property="begin" label="开始时间"></odin:dateEdit>
					<odin:dateEdit property="end" label="结束时间"></odin:dateEdit>
					<odin:select property="aab301" label="行政区划" codeType="AAB301"  filter="aaa102 in('330402','330411')"/>
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>
<odin:hidden property="aac001"/>
<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>     
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="数据导出" handler="exceldaochu"></odin:buttonForToolBar>
 			<odin:separator />
 			<odin:buttonForToolBar text="全选" handler="seleAll"></odin:buttonForToolBar> 	 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="780" height="520" pageSize="2000" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="isselect" type="boolean"/>
				<odin:gridDataCol name="eac075" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aac077" />
				<odin:gridDataCol name="aac076" />
				<odin:gridDataCol name="aae004" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae007" />
				<odin:gridDataCol name="aac079" />
				<odin:gridDataCol name="operatorname" />
				<odin:gridDataCol name="aae036" />
				<odin:gridDataCol name="eac024" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="选择"  dataIndex="isselect" editor="checkbox" edited="true" />				
				<odin:gridColumn  header="转入类型"  dataIndex="eac075" width="80" />
				<odin:gridColumn  header="身份证"  dataIndex="aae135" width="80" />
				<odin:gridColumn  header="手册号"  dataIndex="eac001" width="70" />
				<odin:gridColumn  header="姓名"  dataIndex="aac003" width="70" />
				<odin:gridColumn  header="转出地社保机构名称"  dataIndex="aac077" width="150" />
				<odin:gridColumn  header="转出地社保机构地址"  dataIndex="aac076" width="150" />
				<odin:gridColumn  header="收件人"  dataIndex="aae004" width="70" />
				<odin:gridColumn  header="转出地社保联系电话"  dataIndex="aae007" width="70" />
				<odin:gridColumn  header="转出地邮政编码"  dataIndex="aac079" width="60" />
				<odin:gridColumn  header="经办人"  dataIndex="operatorname" width="60" />
				<odin:gridColumn  header="经办时间"  dataIndex="aae036" width="80" />
				<odin:gridColumn  header="回退" dataIndex="eac024" width="50" isLast="true"/>				
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</td>
</tr>
	
</table>
</odin:base>
</body>
</html>

