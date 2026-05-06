<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>辅助器具供应商及结算单位信息维护</title>
<odin:head/>
<script type="text/javascript" src="lemma.js"></script>
<script type="text/javascript" src="selectStub.js"></script>
<script type="text/javascript" src="eab032ChangeStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/lemmamgmt/SaveAction.do?method=save" method="post">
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
	   <odin:groupBox title="单位信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
		   			<odin:numberEdit property="eab032"  label="单位编号" required="true" colspan="2" onchange="eab032Change1()"/>
		    		<odin:textEdit property="eab033" label="单位名称" required="true"colspan="2"/>
		    		<odin:textEdit property="aka020" label="单位简码"  colspan="2"/>
		    		
		   		</tr>
		   		<tr>
		   		    <odin:textEdit property="aae004" label="联系人姓名"  colspan="2"/>
		   			<odin:numberEdit property="aae005 "label="联系电话"   colspan="2"/>
		    		<odin:textEdit property="aae045" label="法定代表人姓名"  colspan="2"></odin:textEdit>
		    		
		    	</tr>
		   		<tr>
		   			<odin:numberEdit property="aae046 "label="法定代表人身份证号"   colspan="2"/>
		    		<odin:textEdit property=" aae006" label="公司地址"  colspan="2"></odin:textEdit>
		    		<odin:textEdit property="aae159" label="电子邮箱"  colspan="2"></odin:textEdit>
		    		
		    	</tr>
		    	<tr>
		    		<odin:numberEdit property="aae007" label="邮政编码"   colspan="2"/>
		    		<odin:select property="aae008" label="发放银行" codeType="aae008" colspan="2"/>
		    		<odin:numberEdit property="aae010" label="银行帐号"   colspan="2"/>
		    		
		    	</tr>
		    	<tr>
		    		<odin:numberEdit property="eaz049" label="开户银行"   colspan="2"/>
		    		<odin:numberEdit property="aae009" label="银行账户名称"   colspan="2"/>
		    		<odin:textEdit property="aae013" label="备注"  colspan="2"></odin:textEdit>
		    	</tr>
		   </table>
		</odin:groupBox>
	</td>	   
</tr>		   
</table>
<!--<table width="100%">
	<tr>
		<td width="765" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>	

<odin:editgrid property="list" applyTo="grid1" title="辅助器具信息" height="200" width="785" sm="row">
	<odin:gridDataModel>
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="aae019" />
 			<odin:gridDataCol name="eac062" />
 			<odin:gridDataCol name="eac063" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
 			<odin:gridColumn id="yes" header="辅助器具编码" width="290" dataIndex="aaa036" />
 			<odin:gridColumn  header="辅助器具名称" dataIndex="aaa037"width="400" />  
 			<odin:gridColumn  header="器具单位" dataIndex="aae019" editor="number" edited="true" width="400" />
 			<odin:gridColumn  header="器具型号" dataIndex="eac062" width="230" />
 			<odin:gridColumn  header="器具价格" dataIndex="eac062" width="230" />
 			<odin:gridColumn  header="生产日期" dataIndex="eac063" width="230" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>
-->
</odin:form>
<script>
	Ext.onReady(function(){	
		 select(queryExpMasterSuccess,null);
	});
    function queryExpMasterSuccess(response){
    	var eab032 = response.data;
    	document.all.eab032.value=eab032;
    	
  	 }
  
</script>
</odin:base>
</body>
</html>

