<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam> 
</head> 
<body>
<odin:base>
<script type="text/javascript" src="updatezyyl.js"></script>
<script type="text/javascript" src="getaaz308Stub.js"></script>
<script type="text/javascript" src="gethyStub.js"></script>
<script type="text/javascript" src="getYLCHPZqkbStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="打印(<u>S</u>)"  handler="selePrint" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/xianshangylzy/updatezyyl/SaveAction.do?method=save" method="post">
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="查询信息"> 
		   <table>
		      <tr>
		         <td>
		            <odin:textEdit property="qlsxbh"   label="权利事项" width="400"/>
		         </td>
		      </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
<table width="100%" >     
		
		
</table>
<odin:groupBox title="凭证信息"> 
		   <table>
		      <tr>
		        <odin:textEdit property="pzh"   label="凭证号" width="200" colspan="4"  readonly="true"/>
		        <odin:textEdit property="ccrq"  label="生成日期" width="150" readonly="true"/>  
			  </tr>	
			  <tr> 	
				<odin:textEdit property="xm"  label="姓名" width="150" readonly="true"/>	
				<odin:textEdit property="sfz"  label="身份证" width="150" readonly="true"/>	
				<odin:textEdit property="ylbzh"  label="医疗保障号" width="150" readonly="true"/>
			</tr>
			 <tr>	
				<odin:textEdit property="hjszd"  label="户籍所在地" width="150" readonly="true"/>	
				<odin:textEdit property="hjlx"  label="户籍类型" width="150" readonly="true"/>
				<odin:textEdit property="jbylbxlx"  label="基本医疗保险类型" width="150" readonly="true"/>
			</tr>
			 <tr>	
				<odin:textEdit property="zcd"  label="转出地" width="150" readonly="true"/>
				<odin:dateEdit property="chqssj" label="参合起始时间"  format="Ym" required="true"></odin:dateEdit>
				<odin:dateEdit property="chjssj" label="参合结束时间"  format="Ym" required="true"></odin:dateEdit>
				
			</tr>
			 <tr>	
				<odin:numberEdit property="sjjfys"  label="其中累计实际缴费月数" width="150" required="true"/>
				<odin:numberEdit property="gzye"  label="个人账户余额" width="150" decimalPrecision="2" required="true"/> 
				<odin:numberEdit property="xzqhdm"  label="行政区代码" width="150"/>
			</tr>
			 <tr>
			 	<odin:textEdit property="jgmc"  label="机构名称"  width="150"/>	
				<odin:textEdit property="dz"    label="地址"  width="150"/>
				<odin:numberEdit property="yzbm"  label="邮政编码" width="150"/>
			</tr>
			 <tr>	
			 	
				<odin:textEdit property="lxr"  label="联系人" width="150"/>
				<odin:textEdit property="lxdh"  label="联系电话" width="400" colspan="4"/>
				
			 </tr>
		   </table>
		   <odin:hidden property="aaz002"/>
		   <odin:hidden property="aaz308"/>
		   <odin:hidden property="saveData"/>
		</odin:groupBox>
</odin:form>


<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="医疗参合凭证情况" />
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doAdd" />
	<odin:buttonForToolBar text="减少" handler="doCancel" isLast="true" />
</odin:toolBar>

<odin:editgrid property="tasktable"  topBarId="btnToolBar" width="784" height="400"  autoFill="false" url="/common/pageQueryAction.do?method=query" afteredit="changesys">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="xh"/>
  <odin:gridDataCol name="time"/>
  <odin:gridDataCol name="ys"/>   
  <odin:gridDataCol name="wzgzye" />
  <odin:gridDataCol name="yzgzye" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="序号"  width="80" dataIndex="xh" editor="text" hidden="true" edited="false" />
  <odin:gridColumn  header="起始时间" width="200" dataIndex="time"  editor="text" format="Ym" edited="true" />
  <odin:gridColumn  header="月数" width="150" dataIndex="ys"  editor="number"  edited="true" />
  <odin:gridColumn  header="未转个帐余额" width="200" dataIndex="wzgzye"  editor="number" decimalPrecision="2"  edited="true" />
  <odin:gridColumn  header="已转个帐余额" width="200" dataIndex="yzgzye"  editor="number" decimalPrecision="2" edited="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>

</odin:base>
<script>
	Ext.onReady(function(){
	    
	    document.all.qlsxbh.value='<%=request.getParameter("qlsxbh")%>';
	    document.all.aaz002.value='<%=request.getParameter("aaz002")%>';
	    
	    var qlsxbh=document.all.qlsxbh.value;
	    if(qlsxbh!="null"&&qlsxbh!=""){
	    	query();
	    }else{
	    	document.all.qlsxbh.value="";
	    }
	    
	});
</script> 
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

