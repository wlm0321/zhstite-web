<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定期待遇规则设置</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
			  function doRDbClick(grid,rowIndex,e)
              {
                  Ext.getCmp('window').show(Ext.getCmp('window'));
              }			  
</script>
<odin:window id="window" src="/pages/oldagemgmt/policyadjust/PolicyAdjustInfo.jsp" width="750" height="200"></odin:window>
<table width="98%" align="center">     
<tr>
	<td>
		<odin:groupBox title="待遇调整">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="EAE068" label="规则编码"/> 
			     <odin:textEdit property="EA8E068" label="规则名称" colspan="4" width="397"/>
			   </tr>			   
			   <tr>			      
			     <odin:textEdit property="E2IC038" label="政策编码" />
			     <odin:textEdit property="EIC7039" label="政策名称" colspan="4" width="397" />
			   </tr>					   
			   <tr>			      
			     <odin:select property="AAYE008" label="待遇调整项目" data="['1', '基础养老金'],['2', '社会福利金']"></odin:select>
			     <odin:textEdit property="EI5C039" label="待遇调整值"  />
			     <odin:select property="AA4E008" label="代发机构" data="['1', '工行'],['2', '农行']"></odin:select>
			   </tr>			   	   
			   <tr>			      
			     <odin:dateEdit property="A5AE030" label="开始时间" />
			     <odin:dateEdit property="AA6E031" label="终止时间"  />
			   </tr>		   
			</table>
		</odin:groupBox> 				
	</td>	
</tr>
</table>
<table width="98%" align="center"> 
<tr>
	<td width="450" align="left"  valign="top"><div id="div_grid"></div>
	
	<table align="left">
	<tr><td style="font-size:12px">SQL语句：</td></tr>
	<tr>
	<odin:textarea property="aab011" value="select * from tabel;"  cols="86" rows="5" />
	</tr>
	<tr><td width="70" colspan="6" align="right" ><odin:button text="预览" handler ="doRDbClick" /></td></tr>
	</table> 

	</td>
    <td width="300" align="left" valign="top"><div id="div_grid2"></div></td> 
</tr>
</table>

<table border="0" id="myform" align="center" width="750" height="10" cellpadding="0" cellspacing="0">
	
    <tr>
    <td width="430"></td>
    <td></td>
    <td width="70"><odin:button text="&nbsp保  存&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp关  闭&nbsp" handler ="doSave" /></td>
   </tr>
</table>
<odin:gridSelectColJs name="EKA003" selectData="['1','退休类别'],['2','年龄'],['3','险种'],['4','缴费年限']"></odin:gridSelectColJs>
<odin:gridSelectColJs name="AKA061" selectData="['1','>'],['2','<'],['3','='],['4','>='],['5','<='],['6','!=']"></odin:gridSelectColJs>
<odin:gridSelectColJs name="AAE013" selectData="['1','and'],['2','or']"></odin:gridSelectColJs>
<odin:editgrid property="grid1" applyTo="div_grid" autoFill="false" title="调资人群设置" width="460" height="200">
<odin:gridDataModel>
  <odin:gridDataCol name="EKA003" />
  <odin:gridDataCol name="AKA061" /> 
  <odin:gridDataCol name="AKA060" />  
  <odin:gridDataCol name="AAE013" isLast="true"/> 
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridEditColumn  header="类型" dataIndex="EKA003" width="120" selectData="['1','退休类别'],['2','年龄'],['3','险种'],['4','缴费年限']" editor="select"/>
  <odin:gridEditColumn  header="逻辑关系" dataIndex="AKA061" width="80" selectData="['1','>'],['2','<'],['3','='],['4','>='],['5','<='],['6','!=']" editor="select"/>
  <odin:gridEditColumn  header="值" dataIndex="AKA060" width="120" editor="text"/>
  <odin:gridEditColumn  header="条件" dataIndex="AAE013" width="80"  selectData="['1','and'],['2','or']" editor="select" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['退休类别','=','企业退休','and'],
        ['年龄','>','25','and'],
        ['险种','=','医保','and'],
        ['缴费年限','>','10','']
</odin:griddata>		
</odin:editgrid>

<odin:editgrid property="grid3" applyTo="div_grid2" autoFill="false" title="调资人群例外" width="280" height="300">
<odin:gridDataModel>
  <odin:gridDataCol name="iscode" />
  <odin:gridDataCol name="name" isLast="true"/> 
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="社保编号" dataIndex="iscode" width="100" />
  <odin:gridColumn header="姓名" dataIndex="name" width="100"  isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['10000001','王明']
</odin:griddata>		
</odin:editgrid>


</odin:base>
</body>
</html>

