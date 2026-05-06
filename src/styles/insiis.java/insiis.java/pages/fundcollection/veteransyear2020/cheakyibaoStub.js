//ODA Generated JavaScript Stub for FreelanceFillYear2020VS.java.cheakyibao
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="cheakyibaoStub.js"></script>
function cheakyibao(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/freelancefillyear2020/CheakyibaoAction.do?method=cheakyibao',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

