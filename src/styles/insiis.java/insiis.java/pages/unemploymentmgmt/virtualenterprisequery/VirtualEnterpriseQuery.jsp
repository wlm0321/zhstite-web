<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="VirtualEnterpriseQuery.js"></script>
<script type="text/javascript" src="findInfomationStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="2"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected ="retrivePersonInfo" />

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:buttonForToolBar text="查询(<U>S</U>)"  isLast="true"  handler="query" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar>  
<odin:hidden property ="aac001"/>
<table  border="0" align="center" width="100%"  cellpadding="0" cellspacing="0" >	
<tr>
	<td>		
		<odin:groupBox title="转入信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">						
				<tr>
			   		   <td><odin:textEdit property="aab004" label="单位名称"/>	</td> 
			   		  <td> <odin:dateEdit property="aae216"  label="操作时间"  /> </td> 
			   		   <td> <odin:dateEdit property="aae216_1"  label="至"  /> </td>   	
			   	</tr>		             
          </table> 
      </odin:groupBox>  
	</td>
</tr>
<odin:gridSelectColJs name="eje001" codeType="eje001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac170" codeType="eac170"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac071" codeType="eac071"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="aac004"></odin:gridSelectColJs>

<tr>
	<td>					
	<odin:editgrid property="list" title="单位人员信息" counting="true" grouping="true" groupCol="hz" forceNoScroll="true" autoFill="false" width="790" height="340">
		<odin:gridDataModel >
				<odin:gridDataCol name="hz" />
				<odin:gridDataCol name="ejc001" />
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aac004"/>
				<odin:gridDataCol name="aae135"/>			
				<odin:gridDataCol name="aac076"/>
				<odin:gridDataCol name="aae041"/>
				<odin:gridDataCol name="aae042"/>
				<odin:gridDataCol name="ejc002"/>
				<odin:gridDataCol name="aae217"/>		
				<odin:gridDataCol name="eae007"/>
				<odin:gridDataCol name="eae008"/>	
				<odin:gridDataCol name="aac080"/>
				<odin:gridDataCol name="aac078"/>			
		  		<odin:gridDataCol name="aae011"/>
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				<odin:gridColumn  header="手册编号"  dataIndex="ejc001" width="100" hidden="true"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>		
				<odin:gridColumn  header="性别" dataIndex="aac004" width="80"  editor="select" codeType="aac004"/>			
			    <odin:gridColumn  header="身份证号"  dataIndex="aae135" width="150"/>
			    <odin:gridColumn  header="缴费单位名称"  dataIndex="aac076" width="150"/>
			    <odin:gridColumn  header="缴费开始时间"  dataIndex="aae041" width="80"/>
			    <odin:gridColumn  header="缴费终止时间"  dataIndex="aae042" width="80"/>
			   	<odin:gridColumn  header="视作月数"  dataIndex="ejc002" width="80" />	
			   	<odin:gridColumn  header="操作时间"  dataIndex="aae217" width="80"  />			
			 	<odin:gridColumn  header="开始年月"  dataIndex="eae007" width="80"  hidden="true"/>
			    <odin:gridColumn  header="结束年月"  dataIndex="eae008" width="80"  hidden="true"/>	  
			    <odin:gridColumn  header="转出地开户银行"  dataIndex="aac080" width="120"  hidden="true"/>	
			    <odin:gridColumn  header="转出地银行帐号"  dataIndex="aac078" width="120"  hidden="true"/>		   
			    <odin:gridColumn  header="经办人"  dataIndex="aae011" width="100"  hidden="true"/>									
				<odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"  hidden="true"/>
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
</odin:base>
</body>
</html>
<tags:SysCalControl/>

