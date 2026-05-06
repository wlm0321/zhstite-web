<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>辅助器具更换维修登记</title>
<odin:head/>
<script type="text/javascript" src="lemma.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/benefitconfirm/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls=""/>
</odin:toolBar>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="辅助器具信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
		   			<odin:numberEdit property=" "  label="辅助器具编码"  />
		    		<odin:textEdit property=" " label="辅助器具名称"/>
		    		<odin:select property=" "label="辅助器具更换维修类型"  />
		   		</tr>
		   		<tr>
					<odin:textEdit property=" " label="器具型号"></odin:textEdit>
		    		<odin:dateEdit property="qq" label="维修日期" format="Ym" required="true" readonly="false" onchange="" />
		    		<odin:numberEdit property=" "label="维修费用"  />
		    	</tr>
		    	<tr>
		    		<odin:textEdit property=" " label="备注" colspan="3"/>
		   		</tr>
		   		<tr>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>	   
</tr>		   
</table>

<table width="100%">
	<tr>
		<td width="765" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>	
	<odin:editgrid property="list" applyTo="grid1" title="供应商信息" height="200" width="785" sm="row">
	<odin:gridDataModel>
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="aae019" />
 			<odin:gridDataCol name="eac062" />
 			<odin:gridDataCol name="eac063" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
 			<odin:gridColumn  header="供应商名称" dataIndex="aaa037"width="400" />  
 			<odin:gridColumn  header="联系电话" dataIndex="aae019" editor="number" edited="true" width="400" />
 			<odin:gridColumn  header="器具价格" dataIndex="eac062" width="400" />
 			<odin:gridColumn  header="生产日期" dataIndex="eac063" width="400" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

