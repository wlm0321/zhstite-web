//ODA Generated JavaScript Stub for FillmedYearApply2020VS.java.getAae200AndAae030
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae200AndAae030Stub.js"></script>
function getAae200AndAae030(aaz157,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz157 = aaz157;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/FillMedYear2020/GetAae200AndAae030Action.do?method=getAae200AndAae030',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

