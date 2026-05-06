<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休（供养）人员资格认证</title>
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
<table width="98%" align="center">     
<tr>
	<td>
		<odin:groupBox title="查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="AAE001" label="年度" required="true"  /> 
			     <odin:select property="AAE147"  data="['1', '本统筹地区'],['2', '省内跨统筹地区'],['3', '跨省(外省)']" label="本人长期生活地" required="true"></odin:select>
			     <odin:select property="EAC016" label="人群类别" data="['1', '退休'],['2', '供养']" required="true"/>
			   </tr>
			   <tr>
			     <odin:dateEdit property="AAC006" mask="yyyy-mm-dd" label="出生日期" required="true" /> 
			     <odin:select property="EAB009" editor="true" data="['1', '北苑街道'],['2', '稠城街道'],['3', '吴宁街道'],['4', '廿三里街道']" label="乡镇街道编码" required="true" ></odin:select>
			     <odin:select property="EAB010" editor="true" data="['1', '穆斯林社区'],['2', '鸡鸣山社区']" label="社区或村编码" required="true" ></odin:select>
			   </tr>
			   <tr>
			     <odin:select property="AIC161" data="['18', '不享受增资丧葬抚恤金'],['19', '一次性缴纳退休'],['20', '正常退休'],['21', '工伤提前退休']" label="退休类别" /> 
			     <odin:select property="AIC332" editor="true" data="['01', '正常退休(农民)'],['02', '正常退休(居民)'],['03', '工伤退休(农民)'],['04', '工伤退休(居民)']" label="供养类别"  ></odin:select>
			   </tr>			   
			</table>
		</odin:groupBox> 				
	</td>	
</tr>
</table>
<table align="center"><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
<odin:gridWithCheckBox property="grid1" applyTo="div_grid" title="业务信息" width="750" height="360">
<odin:gridDataModel>
  <odin:gridDataCol name="second" />   
  <odin:gridDataCol name="third"/>
  <odin:gridDataCol name="fourth"/>
  <odin:gridDataCol name="fifth"/>
  <odin:gridDataCol name="sixth"/>
  <odin:gridDataCol name="seventh"/>
  <odin:gridDataCol name="eighth"/>
  <odin:gridDataCol name="ninth"/>
  <odin:gridDataCol name="tenth"/>
  <odin:gridDataCol name="eleventh" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridSmColumn />
  <odin:gridColumn  header="社保编码" dataIndex="second" width="70"/>
  <odin:gridColumn  header="身份证号码"  dataIndex="third" width="70"/>
  <odin:gridColumn  header="姓名" dataIndex="fourth" width="70"/>
  <odin:gridColumn  header="性别" dataIndex="fifth" width="70"/>
  <odin:gridColumn  header="出生日期" dataIndex="sixth" width="70"/>
  <odin:gridColumn  header="联系地址" dataIndex="seventh" width="70"/>
  <odin:gridColumn  header="邮政编码" dataIndex="eighth" width="70"/>
  <odin:gridColumn  header="认证状态" dataIndex="ninth" width="70"/>
  <odin:gridColumn  header="有效标志" dataIndex="tenth" width="70"/>
  <odin:gridColumn  header="备注" dataIndex="eleventh" width="70" isLast="true" />
</odin:gridColumnModel>
<odin:griddata>
        ['007','331023198410286637','仙道','男','1984-10-28','义乌','310015','是','是','无']
</odin:griddata>		
</odin:gridWithCheckBox>

<iframe frameborder='0' width='98%' height='25' src='<%=ctxpath%>/pages/oldagemgmt/statusprove/StatusProve_button.jsp'></iframe> 
</odin:base>
</body>
</html>

