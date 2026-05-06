//ODA Generated JavaScript Stub for LxInfoSelectVS.java.hsjo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="hsjoStub.js"></script>
function hsjo(hskwlsh,aac001,aac001jzbu,fkjg,fksm,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hskwlsh = hskwlsh;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac001jzbu = aac001jzbu;
  ODA_TRANSMIT_OBJECT.fkjg = fkjg;
  ODA_TRANSMIT_OBJECT.fksm = fksm;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/LxInfoSelect/HsjoAction.do?method=hsjo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

