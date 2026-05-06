<%--
 模块名称：失业待遇终止
 创建者：王义红
 日期：2008-04-22
--%>
<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业待遇终止</title>
<script type="text/javascript" src="canChangeStub.js"></script>
<script type="text/javascript" src="BenefitTerminate.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>


<odin:head/>
<odin:MDParam></odin:MDParam>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected ="doSelect" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitterminate/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  isLast="true"  handler="save" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar>  
<odin:hidden property ="aac001"/>
<odin:hidden property ="aaz001"/>
<odin:hidden property ="aaz159"/>
<odin:hidden property ="eab036"/>
<odin:hidden property ="ejc001"/>
<odin:hidden property ="ajc097"/>

<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">	
<tr>
	<td>
		<odin:groupBox title="操作"> 
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">			
			   <tr>
			     <odin:select property="eac060" label="停止原因"  codeType="eac060" required="true" filter="aaa105='4003' and aaa102 not in ('400301','400302','400303')"/>
			     <odin:dateEdit property="eac061t" label="停止年月"  format="Y-m"  required="true"   onchange="doChangeDate(this)"/>
			     <odin:hidden property="eac061"/>
			        
			   	 <odin:numberEdit property="ajc059" label="剩余月数" required="true"/>
			   </tr>
			   <tr>
			  	 <odin:textEdit property="aab004" label="人员去向" colspan="4" width="430"/>
			  	 <odin:textEdit property="aaa222" label="漏签月数" />
			   </tr>
			   <tr>
			  	 <odin:textEdit property="aae013" label="备注" colspan="4" width="430"/>
			  	 <odin:dateEdit property="ejc007" label="录用时间"/>
			   </tr>			          			             
        </table> 
      	</odin:groupBox>            
	</td>
</tr>
<tr>
	<td>
	<odin:gridSelectColJs name="ejc016" codeType="EJC016"></odin:gridSelectColJs>
		<odin:editgrid property="list" title="发放记录" width="775" height="350"  sm="row">
			<odin:gridDataModel>
			  <odin:gridDataCol name="ejc001" />
			  <odin:gridDataCol name="aac003" />
			  <odin:gridDataCol name="aae135" />
			  <odin:gridDataCol name="ajc097" />
			  <odin:gridDataCol name="eae007" />
			  <odin:gridDataCol name="eae008" />
			  <odin:gridDataCol name="aae002" />
			  <odin:gridDataCol name="ejc016" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridRowNumColumn/>
			  <odin:gridColumn  header="失业证号" dataIndex="ejc001" width="80"/>
			  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
			  <odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
			  <odin:gridColumn  header="领取月数" dataIndex="ajc097" width="80" />
			  <odin:gridColumn  header="起始年月" dataIndex="eae007" width="80"/>
			  <odin:gridColumn  header="终止年月" dataIndex="eae008" width="80"/>
			  <odin:gridColumn  header="发放月份" dataIndex="aae002" width="80"/>
			  <odin:gridColumn  header="发放情况" dataIndex="ejc016"  codeType="EJC016"  editor="select" edited="false" width="80" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:editgrid>          
	</td>
</tr>	
<tr>
	<td>
		<odin:editgrid property="list1" title="顺延记录" width="775" height="330">
			<odin:gridDataModel>
			  <odin:gridDataCol name="ejc001" />
			  <odin:gridDataCol name="aac003" />
			  <odin:gridDataCol name="aae135" />
			  <odin:gridDataCol name="eae009" />
			  <odin:gridDataCol name="eae007" />
			  <odin:gridDataCol name="eae008" />
			  <odin:gridDataCol name="eac064" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridRowNumColumn/>
			  <odin:gridColumn  header="失业证号" dataIndex="ejc001" width="80"/>
			  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
			  <odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
			  <odin:gridColumn  header="顺延月数" dataIndex="eae009" width="80" />
			  <odin:gridColumn  header="起始年月" dataIndex="eae007" width="80"/>
			  <odin:gridColumn  header="终止年月" dataIndex="eae008" width="80"/>
			  <odin:gridColumn  header="漏签月份" dataIndex="eac064" width="80" isLast="true"/>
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
</odin:form>

<script>
	Ext.onReady(function(){
	
		document.all.eac061t.value=SysParam.sysdate.format('Y-m'); //默认设置页面	

	});	
</script>


</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

