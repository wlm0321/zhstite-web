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
<title>发放数据报盘</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" align="center" >     
<tr>
	<td>
		<odin:groupBox title="查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="AAE008" editor="true" data="['0', '工行'],['1', '农行'],['2', '招行'],['3', '邮政']" label="银行行号"  size="16"></odin:select>
			     <td>
			        <table>
			           <tr>			       
			              <odin:dateEdit property="AAE002B" label="医疗年度" format="Y-m" size="10" required="true"/>
			              <td nowrap>---</td>
			              <odin:dateEdit property="AAE002E" size="10"/>
			           </tr>
			        </table>
			     </td>			   	     			       
			     <odin:select property="AAE299" data="['0', '一级待遇'],['1', '二级待遇']" label="待遇类别"  size="16"/>                
			   </tr> 		   
			</table>
		</odin:groupBox> 				
	</td>	
</tr>
</table>
<div style="padding-left:10px">
<odin:tab id="tab" width="98%" height="350">
   <odin:tabModel>
       <odin:tabItem title="发放数据" id="tab1"></odin:tabItem>
       <odin:tabItem title="按单位汇总" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1">
      <table><tr><td><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab2">
      <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont> 
</odin:tab>
</div>
<odin:grid property="grid1" title="发放信息" applyTo="gridDiv_grid1" width="750" height="380">
<odin:gridDataModel>
  <odin:gridDataCol name="first" />  
  <odin:gridDataCol name="third"/>
  <odin:gridDataCol name="fourth"/>
  <odin:gridDataCol name="fifth"/>
  <odin:gridDataCol name="sixth"/>
  <odin:gridDataCol name="seventh" type="float"/>
  <odin:gridDataCol name="eighth" type="float"/>
  <odin:gridDataCol name="ninth"  />
  <odin:gridDataCol name="second" isLast="true"/>   
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="社保编码"  dataIndex="first" width="70"/>
  <odin:gridColumn  header="姓名"  dataIndex="third" width="70"/>
  <odin:gridColumn  header="身份证" dataIndex="fourth" width="70"/>
  <odin:gridColumn  header="联系地址" dataIndex="fifth" width="70"/>
  <odin:gridColumn  header="邮政编码" dataIndex="sixth" width="70"/>
  <odin:gridColumn  header="银行行号" dataIndex="seventh" width="70"/>
  <odin:gridColumn  header="支付金额" dataIndex="eighth" width="70"/>
  <odin:gridColumn  header="其中补发金额" dataIndex="ninth" width="100"/>
   <odin:gridColumn  header="退休类别" dataIndex="second" width="70" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['007','关羽','331023198510286637','义乌','310015','工行',200,10,'正常退休']
</odin:griddata>		
</odin:grid>

<odin:grid property="grid2" title="发放信息" applyTo="gridDiv_grid2" width="750" height="380">
<odin:gridDataModel>
  <odin:gridDataCol name="first" />
  <odin:gridDataCol name="second" />   
  <odin:gridDataCol name="third"/>
  <odin:gridDataCol name="fourth"/>
  <odin:gridDataCol name="fifth"/>
  <odin:gridDataCol name="sixth"/>
  <odin:gridDataCol name="seventh" />
  <odin:gridDataCol name="eighth" type="float"/>
  <odin:gridDataCol name="ninth" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="社保编码"  dataIndex="first" width="70"/>
  <odin:gridColumn  header="单位编号" dataIndex="second" width="70"/>
  <odin:gridColumn  header="姓名"  dataIndex="third" width="70"/>
  <odin:gridColumn  header="身份证" dataIndex="fourth" width="70"/>
  <odin:gridColumn  header="联系地址" dataIndex="fifth" width="70"/>
  <odin:gridColumn  header="邮政编码" dataIndex="sixth" width="70"/>
  <odin:gridColumn  header="银行行号" dataIndex="seventh" width="70"/>
  <odin:gridColumn  header="支付金额" dataIndex="eighth" width="70"/>
  <odin:gridColumn  header="其中补发金额" dataIndex="ninth" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['007','001','关羽','331023198510286637','义乌','310015','工行',200,10]
</odin:griddata>		
</odin:grid>

<br>
<table border="0" id="myform3" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="510"></td>
    <td width="60" ><odin:button text="操作日志" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp清屏&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp查询&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table>
</odin:base>
</body>
</html>

