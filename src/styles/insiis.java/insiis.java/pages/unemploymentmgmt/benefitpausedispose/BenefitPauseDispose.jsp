<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业待遇暂停人员处理</title> 
<odin:head/>

<script type="text/javascript" src="BenefitPauseDispose.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>

<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitpausedispose/SaveAction.do?method=save" method="post">

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<table width="100%" align="center" >  
	<tr>
		<td>
			<odin:groupBox title="查询条件">
			<table width="100%"  cellpadding="0" cellspacing="0" >
			<odin:tabLayOut/>  
			   <tr>
	           		<odin:textEdit property="aae002" label="暂停办理年月" />
		   			<td>
						<odin:button text="查 询" handler="doQuery"/>
					</td>
					<td></td><td></td>
					<td></td>
			   </tr>			    		   			    		   
			</table>
			</odin:groupBox>
	   </td>	
	</tr>   
	<tr>
		<td>
			<odin:groupBox title="变动信息">
			<table width="100%"  cellpadding="0" cellspacing="0" >
			<odin:tabLayOut/>  
				<tr> 
					<odin:select property="eac059" label="待遇变动类型"  required="true" codeType="eac059" filter="aaa102 in('4002','4003')"  onchange="eac059Change"/> 
      				<odin:select property="eac060" label="待遇变动原因" required="true" codeType="eac060" /> 
   				</tr>			    		   			    		   
			</table>
			</odin:groupBox>
	   </td>	
	</tr>   
	<tr>
		<td>
			<odin:gridSelectColJs name="aic161" codeType="AIC161"></odin:gridSelectColJs>
			<odin:editgrid property="list"  title="暂停人员信息" width="770" autoFill="false" height="300" beforeedit="doReady" rowDbClick="doClick" sm="row">
				<odin:gridDataModel>
					<odin:gridDataCol name="check" />
					<odin:gridDataCol name="aac001" />
					<odin:gridDataCol name="aaz001" />
					<odin:gridDataCol name="aaz159" />
				  	<odin:gridDataCol name="eac001" />
				  	<odin:gridDataCol name="ejc001" />
				  	<odin:gridDataCol name="aac003" />
				  	<odin:gridDataCol name="aae135" />
				  	<odin:gridDataCol name="eae007" />
				  	<odin:gridDataCol name="eae008" />
				  	<odin:gridDataCol name="eac061" />
				  	<odin:gridDataCol name="operatorname" />
				  	<odin:gridDataCol name="aae217" />
				  	<odin:gridDataCol name="aae013" isLast="true"/>
				</odin:gridDataModel>
				<odin:gridColumnModel>
				  	<odin:gridRowNumColumn />
				  	<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
				  	<odin:gridColumn  header="" dataIndex="aac001" hidden="true"/>
				  	<odin:gridColumn  header="" dataIndex="aaz001" hidden="true"/>
				  	<odin:gridColumn  header="" dataIndex="aaz159" hidden="true"/>
				  	<odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" width="80"/>
				  	<odin:gridColumn  header="失业证号" dataIndex="ejc001" edited="false" width="60"/>
				  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				  	<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				  	<odin:gridColumn  header="享受开始年月" dataIndex="eae007" width="80"/>
				  	<odin:gridColumn  header="享受开始年月" dataIndex="eae008" width="80" />
				  	<odin:gridColumn  header="暂停年月" dataIndex="eac061" width="60"/>
				  	<odin:gridColumn  header="经办人" dataIndex="operatorname" width="50"/>
				  	<odin:gridColumn  header="经办时间" dataIndex="aae217" width="132"/>
				  	<odin:gridColumn  header="备注" dataIndex="aae013" width="80" isLast="true"/>
				</odin:gridColumnModel> 
				<odin:gridJsonData>
					{
				        data:[]
				    }
				</odin:gridJsonData>		
			</odin:editgrid>   
		</td>
	</tr>

<odin:hidden property="saveData"/>	
	
</table>
 
<script>

	Ext.onReady(function(){
		document.all.aae002.value=SysParam.pjym;	 
 	});

</script> 	
 
</odin:form>
</odin:base>
</body>
</html>


<tags:SysCalControl/>

