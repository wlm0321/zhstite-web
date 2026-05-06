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
<title>企业退休待遇审核详细信息</title>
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
<tr><td>
<odin:groupBox title="退休待遇审核详细信息">
 <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:dateEdit property="RTDATE" label="退休时间" width="122" required="false" disabled="true"/> 
     <odin:dateEdit property="BGDATE" label="待遇开始享受年月" width="122" required="false" disabled="true"/>   
	 <odin:select property="AIC161" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="退休类别" width="122" required="false" disabled="true"></odin:select>
   </tr>
   <tr> 
   <odin:select property="ALA040" editor="true" data="['1', '伤残一级'],['2', '伤残二级'],['3', '伤残三级'],['4', '伤残四级']" label="伤残等级" width="122" required="false" disabled="true"></odin:select>
   <odin:textEdit property="TZYM" label="其中统帐前缴费年限" width="139" required="false" disabled="true"/>
   <odin:dateEdit property="EAC026" label="荣誉时间" width="122" required="false" disabled="true"/>
   </tr>
   <tr> 
   <odin:select property="AAE145" editor="true" data="['1', '社保直接发放'],['2', '单位代发'],['3', '社会化发放（银行）'],['4', '邮政'],['5', '代理']" label="支付方式" width="122" required="false" disabled="true"></odin:select>
   <odin:select property="AAC015" editor="true" data="['1', '初级工'],['2', '中级工'],['3', '高级工'],['4', '技师'],['5', '高级技师'],['6', '普工职称'],['9', '其他']" label="工人技术等级[级别]" width="122" required="false" disabled="true"></odin:select>
   <odin:select property="EAC025" editor="true" data="['0', '无'],['1', '建国前老工人'],['2', '国家劳模'],['3', '省级劳模'],['4', '省先进工作者'],['5', '市级劳模'],['21', '五保户'],['22', '低保户'],['23', '特困户']" label="荣誉类别" width="122" required="false" disabled="true"></odin:select>
   </tr>
   <tr> 
   <odin:select property="AAE008" editor="true" data="['1', '中国建设银行'],['2', '中国工商银行'],['3', '中国邮政'],['4', '中国农业银行']" label="代发机构" width="122" required="false" disabled="true"></odin:select>
   <odin:textEdit property="PSJE" label="个人专户储存额" width="139"/>
   <odin:select property="AAC014" editor="true" data="['1', '正高级技术职务'],['2', '副高级技术职务'],['3', '中级技术职务'],['4', '初级技术职务'],['5', '技术员'],['9', '其他']" label="专业技术职务" width="122" required="false" disabled="true"></odin:select>
   </tr>
   <tr> 
   <odin:select property="AAE140" editor="true" data="['01', '企业养老保险'],['02', '机关事业养老保险'],['03', '工伤保险'],['04', '生育保险'],['05', '失业保险'],['06', '基本医疗保险']" label="险种类型" width="122" required="false" disabled="true"></odin:select>
   <odin:textEdit property="EKC029" label="累计医保缴费年限" width="139" required="false" disabled="true"/>
   <odin:select property="EKC009" editor="true" data="['10', '不参加'],['11', '在职公务员'],['12', '在职非公务员'],['13', '在职个体']" label="医保类别" width="122" required="false" disabled="true"></odin:select>
   </tr>
   <tr> 
   <odin:select property="AAE147" editor="true" data="['1', '本统筹地区'],['2', '省内跨统筹地区'],['3', '军官正'],['4', '跨省(外省)']" label="长期生活地" width="122" required="false" disabled="true"></odin:select>
   <odin:textEdit property="LXZJE" label="离退休时账户总金额" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EAC092" label="补发月数" width="139" required="false" disabled="true"/> 
   </tr>
   <tr> 
    <odin:textEdit property="AAE007" label="邮政编码" width="139" required="false" disabled="true"/>
    <odin:select property="AAE146" editor="true" data="['1', '社区管理'],['2', '社保机构管理'],['3', '依托企业管理'],['9', '其他方式管理']" label="社会化管理方式" width="122" required="false" disabled="true"></odin:select> 
    <odin:textEdit property="LJYM" label="累计缴费年限" width="139" required="false" disabled="true"/>
   </tr>
   <tr>
   <odin:select property="AAC019" editor="true" data="['0', '非特殊工种'],['1', '井下'],['2', '有毒'],['3', '有害'],['4', '高温'],['5', '特殊工种标识'],['9', '其他']" label="特殊工种" width="122" required="false" disabled="true"></odin:select>
   <odin:textEdit property="RTYLJ" label="退休时核定养老金" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EAC022" label="特殊工种年限" width="139" required="false" disabled="true"/>
   </tr>
   <tr>              
   <odin:textEdit property="EAC093" label="补发养老金" width="139" required="false" disabled="true"/>
   <odin:textEdit property="DQYLJ" label="其中定期发放养老金" width="139" required="false" disabled="true"/>
   <odin:textEdit property="AAE005" label="联系人电话" width="139" required="false" disabled="true"/>
   </tr>
   <tr>               
   <odin:textEdit property="AAE006" label="联系地址" colspan="4" size="50" required="false" disabled="true"/>
   </tr>
</table>
</odin:groupBox>
</td>
</tr>
</table>
<table border="0" id="myform1" align="center" width="750"  cellpadding="0" cellspacing="0">
   <br>
   <tr>
    <td width="260"></td>
    <td></td>
    <td width="60"><odin:button text="关 闭" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

