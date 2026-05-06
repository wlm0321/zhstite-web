<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员联系信息</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="personconinfo.js"></script>
<script type="text/javascript" src="getcheckRetrieAdminAuditStub.js"></script>

<script type="text/javascript" src="getEac014Stub.js"></script>
<script type="text/javascript" src="getEac015Stub.js"></script>
<script type="text/javascript" src="getEac016Stub.js"></script>

<script type="text/javascript" src="getAae005dyStub.js"></script>
<script type="text/javascript" src="getAae005zjStub.js"></script>
<script type="text/javascript" src="getAae006dyStub.js"></script>
<script type="text/javascript" src="getAae007dyStub.js"></script>
<script type="text/javascript" src="getEac101zjStub.js"></script>
<script type="text/javascript" src="getTelToAcc001Stub.js"></script>

</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="C" alt="true"  fn="deleteInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:buttonForToolBar text="基本医疗保险证打印(<U>P</U>)" handler="printylz" />
	<odin:buttonForToolBar text="离休干部医疗证打印(<U>R</U>)" handler="printlxylz" />
	<odin:opLogButtonForToolBar/>
<!--	<odin:buttonForToolBar text="删除(<U>D</U>)" handler="deleteInfo" iconCls="iconToolBarBtnRemove"/>-->
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
 <odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/personconinfo/SaveAction.do?method=save" method="post">
 	<div id="basicinfo">
 <table >
<!-- 	<tr>-->
<!-- 		<odin:textEdit property="aae005" label="固定电话"  size="40" maxlength="20">-->
<!-- 		</odin:textEdit>-->
<!-- 		<td></td>-->
<!-- 		<odin:textEdit property="aae007" label="邮政编码"  size="40" maxlength="6">-->
<!-- 		</odin:textEdit>-->
<!-- 	</tr>-->
<!-- 	<tr>-->
<!--  		<odin:textEdit property="eac101" label="手机"  size="40" maxlength="11">-->
<!-- 		</odin:textEdit>-->
<!-- 		 <td></td>-->
<!-- 		<odin:textEdit property="eac102" label="手机2"  size="40" maxlength="11" >-->
<!-- 		</odin:textEdit>-->
<!-- 	</tr>-->
<!-- 	<tr>-->
<!-- 		<odin:textEdit property="aae006" label="联系地址"  maxlength="100" size="95" colspan="8" >-->
<!-- 		</odin:textEdit>-->
<!-- 	</tr>-->
<!-- 	<tr>-->
<!-- 		<odin:textEdit property="aae014" label="其他联系信息"  maxlength="100" size="95" colspan="8" >-->
<!-- 		</odin:textEdit>-->
<!-- 	</tr><tr>-->
<!-- 		<odin:textEdit property="aae015" label="家属联系信息"  maxlength="100" size="95" colspan="8" >-->
<!-- 		</odin:textEdit>-->
<!-- 	</tr><tr>-->
<!-- 		<odin:textEdit property="aae016" label="办理业务内容"  maxlength="100" size="95" colspan="8">-->
<!-- 		</odin:textEdit>-->
<!-- 	</tr>-->
<!-- 	<tr>-->
<!-- 		<odin:textarea property="aae013" label="备注"  maxlength="100"  rows="4" colspan="9">-->
<!-- 		</odin:textarea>-->
<!-- 	</tr>-->
 	<odin:hidden property="aac001"/>
 	<odin:hidden property="ekz041"/>
 	<odin:hidden property="eac001"/>
 	<odin:hidden property="aac003"/>
 	<odin:hidden property="aae135"/>
 	<odin:hidden property="flag"/>
 	<tr>
  		<odin:numberEdit property="eac101yb" label="医保联系手机"  size="30" maxlength="11">
 		</odin:numberEdit>
 		 <td></td>
 		<odin:textEdit property="aae014yb" label="医保其他联系电话"  size="50" maxlength="100" >
 		</odin:textEdit>
 	</tr>
 	<tr>
 		<odin:textEdit property="eac015" label="医保联系地址"  maxlength="100" size="95" colspan="8" >
 		</odin:textEdit>
 	</tr>
 	<tr>
  		<odin:textEdit property="eac016" label="医保邮政编码"  size="40" maxlength="11">
 		</odin:textEdit>
 		 <td></td>
 		<odin:textEdit property="eac014" label="医保邮寄收款人姓名"  size="40" maxlength="11" >
 		</odin:textEdit>
 	</tr>
 </table>
 </div>
 
 
  	<div id="otherinfo">
 <table >
 	<tr>
  		<odin:textEdit property="tel" label="市民卡绑定手机"  size="40" maxlength="11" readonly="true">
 		</odin:textEdit>
 		 <td></td>
 		<odin:textEdit property="Aae005dy" label="养老待遇联系电话"  size="40" maxlength="11" readonly="true">
 		</odin:textEdit>
 	</tr>
 	<tr>
 		<odin:textEdit property="Aae005zj" label="养老征缴固定电话"  size="40" maxlength="11" readonly="true">
 		</odin:textEdit>
 		 <td></td>
 		<odin:textEdit property="Eac101zj" label="养老征缴手机"  size="40" maxlength="11" readonly="true">
 		</odin:textEdit>
 	</tr>
 	<tr>
 		<odin:textEdit property="Aae006dy" label="养老待遇家庭地址"  size="40" maxlength="11" readonly="true">
 		</odin:textEdit>
 		 <td></td>
 		<odin:textEdit property="Aae007dy" label="养老待遇邮政编码"  size="40" maxlength="11" readonly="true">
 		</odin:textEdit>
 	</tr>
 </table>
 </div>
 
 <odin:groupBoxNew contentEl="basicinfo" property="mygroupBox" title="人员基本信息" collapsible="true"></odin:groupBoxNew>
  <odin:groupBoxNew contentEl="otherinfo" property="mygroupBox1" title="其他部门共享联系信息" collapsible="true"></odin:groupBoxNew>
  </odin:form>
 </odin:base>
<script>
	Ext.onReady(function(){
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
		    var bsdto={};
	      		bsdto.aac001=aac001;
			getcheckRetrieAdminAudit(bsdto,getcheckRetrieAdminAuditSuccess,fail);
	    }
	});
</script>
</body>
</html>

