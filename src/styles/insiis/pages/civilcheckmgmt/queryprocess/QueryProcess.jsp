<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民主评议结果录入</title>
<odin:head/>
<script type="text/javascript" src="DemocraticReview.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>



<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<table width="98%" align="center" >      
<tr>
	<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
	<odin:editgrid property="grid2"  width="786" height="556" autoFill="false"  >
	<odin:gridJsonDataModel>	
		  <odin:gridDataCol name="aac001"/>
		  <odin:gridDataCol name="hkc001"/>
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135"/>
		  <odin:gridDataCol name="hkc051"/>
		  <odin:gridDataCol name="hkc037"/>
		  <odin:gridDataCol name="hkc052"/> 
		  <odin:gridDataCol name="hkc078"/>
		  <odin:gridDataCol name="hkc079" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	  <odin:gridRowNumColumn />
	  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
	  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
	  	  <odin:gridColumn  header="姓名" width="69" edited="false" dataIndex="aac003" />
	  	  <odin:gridColumn  header="身份证" width="70" edited="false" dataIndex="aae135" />
	  	  <odin:gridColumn  header="业务类型" width="70" edited="false" codeType="AAA121" editor="select" dataIndex="aaa121" />
		  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
		  <odin:gridColumn  header="审批意见"  width="250" dataIndex="hkc052" edited="false"/>
		  <odin:gridColumn  header="经办人"   width="60" dataIndex="hkc078" edited="false"  edited="false"/>
		  <odin:gridColumn  header="经办时间" width="80"   dataIndex="hkc079"  edited="false" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>		
	</odin:editgrid>
</tr>
<tr>
	<td>
	   <odin:groupBox title="村/社区核查意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:dateEdit property="hkc185" label="公式开始时间" required="true"></odin:dateEdit>
					<odin:dateEdit property="hkc075" label="公示结束时间" required="true"></odin:dateEdit>
					<td>
					</td>
					<td>
					</td>
					<odin:hidden property="hkc076"/>
		   		</tr>
		   		<tr>
		   		    <odin:textarea property="hkc052" label="社区居委会&nbsp;&nbsp;<br/>(村民委员会)&nbsp;&nbsp;<br/>核查意见&nbsp;&nbsp;" colspan="6"  rows="4" required="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   		     <odin:select property="hkc053" codeType="HKC053" label="核对结果" filter=" aaa102<>'2' " value="1" required="true"></odin:select>
		   			<odin:textEdit property="hkc078" label="经办人" required="true"></odin:textEdit>
		   			<odin:dateEdit property="hkc079" label="经办日期" required="true"></odin:dateEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
</odin:base>
<script>
	Ext.onReady(function(){
	    MDParam = window.dialogArguments;
		document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
	         doSelect(aac001);
			/*odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);*/
	    }else{
	    	alert("不存在人员编码！");
	    }
	});
</script>
</body>
</html>

